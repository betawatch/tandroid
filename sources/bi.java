// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi implements fe, vc9, j99, Continuation, rv2, NativeLifecycleLock.NativePointerCallable, cac {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // vc9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (h41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // rv2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Z1 = ye7.t1(launchActivity.P).Z1(user.id);
        aoc.m(user, this.b, Z1 != null && Z1.video_calls_available, launchActivity, Z1, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // j99
    public final void h(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        wqb wqbVar = (wqb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (chatAttachAlertPhotoLayout.w0) {
            boolean z = o22Var.P1;
            e eVar = o22Var.Z1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof nu4)) {
                return;
            }
            x62 x62Var = chatAttachAlertPhotoLayout.H;
            try {
                if (x62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
                    Q.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.Q0) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = x62Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.N0) {
                    chatAttachAlertPhotoLayout.m0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                    chatAttachAlertPhotoLayout.m0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.N0) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && z3) {
                    i3--;
                }
                zv1 zv1Var = null;
                if (chatAttachAlertPhotoLayout.l1) {
                    if (i3 == 0) {
                        if (!(view instanceof qc0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.v0((qc0) view, null, 0L);
                        o22Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof lq6) {
                    final lq6 lq6Var = (lq6) allPhotosArray.get(i3);
                    if (!lq6Var.h()) {
                        chatAttachAlertPhotoLayout.o1 = lq6Var;
                        final int i4 = i3;
                        lq6Var.j(new Runnable() { // from class: b62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                o22 o22Var2 = chatAttachAlertPhotoLayout2.b;
                                lq6 lq6Var2 = chatAttachAlertPhotoLayout2.o1;
                                lq6 lq6Var3 = lq6Var;
                                if (lq6Var2 == lq6Var3) {
                                    chatAttachAlertPhotoLayout2.o1 = null;
                                    if (o22Var2.P1 || !o22Var2.isShowing() || o22Var2.v2 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != lq6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.n1.h(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                m22 m22Var = o22Var.W3;
                if (m22Var != null && m22Var.O0() && (allPhotosArray.get(i3) instanceof lq6)) {
                    lq6 lq6Var2 = (lq6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (lq6Var2 != null) {
                        chatAttachAlertPhotoLayout.Q(lq6Var2, -1);
                    }
                    o22Var.F0();
                    o22Var.W3.H0(7, true, true, 0, 0, 0L, o22Var.b1(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.y1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, wqbVar);
                PhotoViewer.r0().U1(o22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = o22Var.P3;
                boolean z4 = o22Var.Q3;
                r0.h = i5;
                r0.n = z4;
                if (o22Var.z1 && o22Var.A1) {
                    i2 = 11;
                    if (eVar instanceof zv1) {
                        zv1Var = (zv1) eVar;
                    }
                } else if (o22Var.N2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof zv1) {
                        zv1Var = (zv1) eVar;
                    } else if (!o22Var.Q1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!o22Var.W3.J()) {
                    hm.t1(Q.getFragmentView().findFocus());
                    hm.t1(o22Var.c.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof lq6) {
                        ((lq6) obj).a = o22Var.V0().getText();
                    }
                    if (obj instanceof pq6) {
                        ((pq6) obj).I = o22Var.V0().getText();
                    }
                }
                if (o22Var.K1 != null) {
                    o22Var.K1.e = allPhotosArray.get(i3) instanceof lq6 ? ((lq6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof lq6) && ((lq6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof lq6) && chatAttachAlertPhotoLayout.Z((lq6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.t0(i3, false);
                }
                hm.d3(new c62(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, zv1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // cac
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        sxa sxaVar = (sxa) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(sxaVar.a).sendRequest(gettmppassword, new lva(sxaVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (bze.a() && ((Integer) task.getResult()).intValue() == 402) ? nz6.h((Context) this.c, (Intent) this.d, this.b).continueWith(new lc((byte) 1), new et3((byte) 21)) : task;
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Z1 = eVar.getMessagesController().Z1(user.id);
                aoc.m(user, z, Z1 != null && Z1.video_calls_available, eVar.getParentActivity(), Z1, eVar.getAccountInstance());
                break;
            case 1:
                u51 u51Var = (u51) this.c;
                (!this.b ? u51Var.k : u51Var.j).remove(Long.valueOf(((ebc) this.d).y));
                u51Var.e.run();
                break;
            case 2:
                ka1 ka1Var = (ka1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    ka1Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    ka1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new t91(b, ka1Var, z3));
                    ka1Var.x.clear();
                    ka1Var.y = false;
                    ka1Var.F = true;
                    ka1Var.w.setVisibility(8);
                    ka1Var.c.g3.O(true);
                } else {
                    ka1Var.getMessagesController().X(new ArrayList(ka1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ka1Var.e0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                j38 j38Var = (j38) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                j38Var.B1();
                j38Var.c1(tL_secureRequiredType, null, null, true, new a28(j38Var, (byte) 4), new d28(j38Var, (byte) 6), z4);
                break;
            case 4:
                ((mf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                va2 va2Var = (va2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                xa2 xa2Var = va2Var.a;
                xa2Var.B1(tL_username, z5, true);
                xa2Var.i3.b0();
                break;
            case 8:
                rg4 rg4Var = (rg4) this.c;
                ig4 ig4Var = (ig4) this.d;
                boolean z6 = this.b;
                short s = ig4Var.j;
                if (s > 0) {
                    rg4Var.E &= ~s;
                } else {
                    (z6 ? rg4Var.G : rg4Var.H).remove(Long.valueOf(ig4Var.h));
                }
                rg4Var.m0();
                rg4Var.C0();
                rg4Var.l0(true);
                if (z6) {
                    rg4Var.t0(1, false);
                    break;
                }
                break;
            case 10:
                boolean z7 = this.b;
                String str = (String) this.d;
                e eVar2 = (e) this.c;
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    Locale locale = Locale.US;
                    String str2 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:"));
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{z7 ? "recover@telegram.org" : "login@stel.com"});
                    if (z7) {
                        intent.putExtra("android.intent.extra.SUBJECT", "Banned phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's banned. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    } else {
                        intent.putExtra("android.intent.extra.SUBJECT", "Invalid phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's invalid. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    }
                    eVar2.getParentActivity().startActivity(Intent.createChooser(intent, "Send email..."));
                    break;
                } catch (Exception unused) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                    alertDialog$Builder.a.S = nd6.M0(2131745766, null);
                    alertDialog$Builder.a.U = nd6.M0(2131747898, "NoMailInstalled");
                    alertDialog$Builder.j(nd6.M0(2131747526, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    public /* synthetic */ bi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ bi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
