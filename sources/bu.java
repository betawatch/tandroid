// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bu(q74 q74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = q74Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        mic micVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                mw0 mw0Var = (mw0) obj;
                while (i < i3 - i2) {
                    mw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new zv1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (hm.L(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                td2 td2Var = (td2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = ye7.t1(i2).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                td2Var.t(i3);
                break;
            case 4:
                md2 md2Var = (md2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = ye7.t1(i2).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                md2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                ym3 ym3Var = (ym3) obj;
                try {
                    SQLiteCursor queryFinalized = nh7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    zj6 zj6Var = new zj6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fh3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    zm3 zm3Var = new zm3();
                                    zm3Var.c = longValue;
                                    zm3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(zm3Var);
                                    zj6Var.k(zm3Var.c, zm3Var);
                                }
                            }
                            b = b3;
                        } else if (fh3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                zm3 zm3Var2 = new zm3();
                                zm3Var2.c = longValue;
                                zm3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(zm3Var2);
                                zj6Var.k(zm3Var2.c, zm3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                zm3 zm3Var22 = new zm3();
                                zm3Var22.c = longValue;
                                zm3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(zm3Var22);
                                zj6Var.k(zm3Var22.c, zm3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        nh7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            zm3 zm3Var3 = (zm3) zj6Var.f(fh3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (zm3Var3 != null) {
                                zm3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        nh7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                zm3 zm3Var4 = (zm3) zj6Var.f(j2);
                                zj6Var.l(j2);
                                if (zm3Var4 != null) {
                                    arrayList4.remove(zm3Var4);
                                }
                            } else {
                                zm3 zm3Var5 = (zm3) zj6Var.f(j2);
                                if (zm3Var5 != null) {
                                    zm3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        nh7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            zm3 zm3Var6 = (zm3) zj6Var.f(user.id);
                            if (zm3Var6 != null) {
                                zm3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new k13((byte) 13));
                    hm.c3(new iw2(ym3Var, arrayList4, zj6Var, (byte) 9));
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 7:
                v74 v74Var = (v74) obj;
                v74Var.m.e(24, new mm0(i3, i2, b3));
                v74Var.m1(2, 14, new lpa(i3, i2));
                break;
            case 8:
                ((q74) obj).a.f1(i3, i2);
                break;
            case 9:
                dc6 dc6Var = (dc6) obj;
                if (dc6Var.d != i3 || dc6Var.e != i2) {
                    dc6Var.d = i3;
                    dc6Var.e = i2;
                    dc6Var.requestLayout();
                    ((xb6) dc6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((ee) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (micVar = mediaController.k0) != null) {
                    try {
                        micVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((iu6) obj).Z[i3] = i2;
                break;
            case 12:
                n77 n77Var = (n77) ((fv) obj).g3;
                View b4 = n77Var.b();
                fv fvVar = n77Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = fvVar.getPaddingTop();
                    int height = fvVar.getHeight() - fvVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        fvVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 15:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 16:
                cqb cqbVar = (cqb) obj;
                cqbVar.J = null;
                cqbVar.e = i3;
                cqbVar.f = i2;
                cqbVar.g();
                cqbVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ bu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ bu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
