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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tt(s84 s84Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = s84Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        inc incVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                qw0 qw0Var = (qw0) obj;
                while (i < i3 - i2) {
                    qw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", uic.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new gw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (ul.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                ie2 ie2Var = (ie2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = qh7.s1(i2).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ie2Var.r(i3);
                break;
            case 4:
                be2 be2Var = (be2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = qh7.s1(i2).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                be2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                un3 un3Var = (un3) obj;
                try {
                    SQLiteCursor queryFinalized = gk7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    qm6 qm6Var = new qm6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (ai3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    vn3 vn3Var = new vn3();
                                    vn3Var.c = longValue;
                                    vn3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(vn3Var);
                                    qm6Var.k(vn3Var.c, vn3Var);
                                }
                            }
                            b = b3;
                        } else if (ai3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                vn3 vn3Var2 = new vn3();
                                vn3Var2.c = longValue;
                                vn3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(vn3Var2);
                                qm6Var.k(vn3Var2.c, vn3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                vn3 vn3Var22 = new vn3();
                                vn3Var22.c = longValue;
                                vn3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(vn3Var22);
                                qm6Var.k(vn3Var22.c, vn3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        gk7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            vn3 vn3Var3 = (vn3) qm6Var.f(ai3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (vn3Var3 != null) {
                                vn3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        gk7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                vn3 vn3Var4 = (vn3) qm6Var.f(j2);
                                qm6Var.l(j2);
                                if (vn3Var4 != null) {
                                    arrayList4.remove(vn3Var4);
                                }
                            } else {
                                vn3 vn3Var5 = (vn3) qm6Var.f(j2);
                                if (vn3Var5 != null) {
                                    vn3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        gk7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            vn3 vn3Var6 = (vn3) qm6Var.f(user.id);
                            if (vn3Var6 != null) {
                                vn3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new g23((byte) 13));
                    ul.e3(new ix2(un3Var, arrayList4, qm6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            case 7:
                x84 x84Var = (x84) obj;
                x84Var.m.e(24, new pm0(i3, i2, b3));
                x84Var.m1(2, 14, new gua(i3, i2));
                break;
            case 8:
                ((s84) obj).a.f1(i3, i2);
                break;
            case 9:
                ue6 ue6Var = (ue6) obj;
                if (ue6Var.d != i3 || ue6Var.e != i2) {
                    ue6Var.d = i3;
                    ue6Var.e = i2;
                    ue6Var.requestLayout();
                    ((oe6) ue6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((rd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (incVar = mediaController.k0) != null) {
                    try {
                        incVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((yw6) obj).Z[i3] = i2;
                break;
            case 12:
                ga7 ga7Var = (ga7) ((xu) obj).h3;
                View b4 = ga7Var.b();
                xu xuVar = ga7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = xuVar.getPaddingTop();
                    int height = xuVar.getHeight() - xuVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        xuVar.scrollBy(0, i8);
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
                tub tubVar = (tub) obj;
                tubVar.J = null;
                tubVar.e = i3;
                tubVar.f = i2;
                tubVar.g();
                tubVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ tt(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ tt(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
