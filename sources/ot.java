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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ot(o84 o84Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = o84Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        bnc bncVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                lw0 lw0Var = (lw0) obj;
                while (i < i3 - i2) {
                    lw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", nic.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new bw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (pl.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                de2 de2Var = (de2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                de2Var.r(i3);
                break;
            case 4:
                wd2 wd2Var = (wd2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = kh7.s1(i2).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                wd2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                on3 on3Var = (on3) obj;
                try {
                    SQLiteCursor queryFinalized = ak7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    lm6 lm6Var = new lm6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (uh3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    pn3 pn3Var = new pn3();
                                    pn3Var.c = longValue;
                                    pn3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(pn3Var);
                                    lm6Var.k(pn3Var.c, pn3Var);
                                }
                            }
                            b = b3;
                        } else if (uh3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                pn3 pn3Var2 = new pn3();
                                pn3Var2.c = longValue;
                                pn3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(pn3Var2);
                                lm6Var.k(pn3Var2.c, pn3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                pn3 pn3Var22 = new pn3();
                                pn3Var22.c = longValue;
                                pn3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(pn3Var22);
                                lm6Var.k(pn3Var22.c, pn3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        ak7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            pn3 pn3Var3 = (pn3) lm6Var.f(uh3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (pn3Var3 != null) {
                                pn3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        ak7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                pn3 pn3Var4 = (pn3) lm6Var.f(j2);
                                lm6Var.l(j2);
                                if (pn3Var4 != null) {
                                    arrayList4.remove(pn3Var4);
                                }
                            } else {
                                pn3 pn3Var5 = (pn3) lm6Var.f(j2);
                                if (pn3Var5 != null) {
                                    pn3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ak7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            pn3 pn3Var6 = (pn3) lm6Var.f(user.id);
                            if (pn3Var6 != null) {
                                pn3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new b23((byte) 13));
                    pl.e3(new dx2(on3Var, arrayList4, lm6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            case 7:
                t84 t84Var = (t84) obj;
                t84Var.m.e(24, new km0(i3, i2, b3));
                t84Var.m1(2, 14, new tta(i3, i2));
                break;
            case 8:
                ((o84) obj).a.f1(i3, i2);
                break;
            case 9:
                pe6 pe6Var = (pe6) obj;
                if (pe6Var.d != i3 || pe6Var.e != i2) {
                    pe6Var.d = i3;
                    pe6Var.e = i2;
                    pe6Var.requestLayout();
                    ((je6) pe6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((md) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (bncVar = mediaController.k0) != null) {
                    try {
                        bncVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((sw6) obj).Z[i3] = i2;
                break;
            case 12:
                aa7 aa7Var = (aa7) ((su) obj).g3;
                View b4 = aa7Var.b();
                su suVar = aa7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = suVar.getPaddingTop();
                    int height = suVar.getHeight() - suVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        suVar.scrollBy(0, i8);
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
                mub mubVar = (mub) obj;
                mubVar.J = null;
                mubVar.e = i3;
                mubVar.f = i2;
                mubVar.g();
                mubVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ ot(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ ot(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
