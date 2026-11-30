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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ at(w64 w64Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = w64Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        bic bicVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                nv0 nv0Var = (nv0) obj;
                while (i < i3 - i2) {
                    nv0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pdc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new cv1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (gl.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                vc2 vc2Var = (vc2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = ce7.s1(i2).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                vc2Var.p(i3);
                break;
            case 4:
                pc2 pc2Var = (pc2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = ce7.s1(i2).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                pc2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                bm3 bm3Var = (bm3) obj;
                try {
                    SQLiteCursor queryFinalized = rg7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ej6 ej6Var = new ej6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fg3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    cm3 cm3Var = new cm3();
                                    cm3Var.c = longValue;
                                    cm3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(cm3Var);
                                    ej6Var.k(cm3Var.c, cm3Var);
                                }
                            }
                            b = b3;
                        } else if (fg3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                cm3 cm3Var2 = new cm3();
                                cm3Var2.c = longValue;
                                cm3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(cm3Var2);
                                ej6Var.k(cm3Var2.c, cm3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                cm3 cm3Var22 = new cm3();
                                cm3Var22.c = longValue;
                                cm3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(cm3Var22);
                                ej6Var.k(cm3Var22.c, cm3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        rg7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            cm3 cm3Var3 = (cm3) ej6Var.f(fg3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (cm3Var3 != null) {
                                cm3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        rg7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                cm3 cm3Var4 = (cm3) ej6Var.f(j2);
                                ej6Var.l(j2);
                                if (cm3Var4 != null) {
                                    arrayList4.remove(cm3Var4);
                                }
                            } else {
                                cm3 cm3Var5 = (cm3) ej6Var.f(j2);
                                if (cm3Var5 != null) {
                                    cm3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        rg7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            cm3 cm3Var6 = (cm3) ej6Var.f(user.id);
                            if (cm3Var6 != null) {
                                cm3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new o03((byte) 13));
                    gl.d3(new lv2(bm3Var, arrayList4, ej6Var, (byte) 9));
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            case 7:
                b74 b74Var = (b74) obj;
                b74Var.m.e(24, new ml0(i3, i2, b3));
                b74Var.m1(2, 14, new dpa(i3, i2));
                break;
            case 8:
                ((w64) obj).a.f1(i3, i2);
                break;
            case 9:
                ib6 ib6Var = (ib6) obj;
                if (ib6Var.d != i3 || ib6Var.e != i2) {
                    ib6Var.d = i3;
                    ib6Var.e = i2;
                    ib6Var.requestLayout();
                    ((bb6) ib6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((dd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (bicVar = mediaController.k0) != null) {
                    try {
                        bicVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((ot6) obj).Z[i3] = i2;
                break;
            case 12:
                t67 t67Var = (t67) ((fu) obj).g3;
                View b4 = t67Var.b();
                fu fuVar = t67Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = fuVar.getPaddingTop();
                    int height = fuVar.getHeight() - fuVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        fuVar.scrollBy(0, i8);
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
                rpb rpbVar = (rpb) obj;
                rpbVar.J = null;
                rpbVar.e = i3;
                rpbVar.f = i2;
                rpbVar.g();
                rpbVar.requestLayout();
                break;
            case 17:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ at(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ at(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
