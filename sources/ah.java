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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements ed, xe9, jb9, Continuation, pv2, NativeLifecycleLock.NativePointerCallable, gcc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ah(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // xe9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (t31) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // pv2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = fg7.s1(launchActivity.P).Y1(user.id);
        gqc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // gcc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        xza xzaVar = (xza) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(xzaVar.a).sendRequest(gettmppassword, new rxa(xzaVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // jb9
    public final void h(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        atb atbVar = (atb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z = j22Var.W0;
            e eVar = j22Var.k1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof jv4)) {
                return;
            }
            u62 u62Var = chatAttachAlertPhotoLayout.S;
            try {
                if (u62Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                    Q.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.b1) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = u62Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.Y0) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.Y0) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && z3) {
                    i3--;
                }
                ov1 ov1Var = null;
                if (chatAttachAlertPhotoLayout.v1) {
                    if (i3 == 0) {
                        if (!(view instanceof ac0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.K0((ac0) view, null, 0L);
                        j22Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof rr6) {
                    final rr6 rr6Var = (rr6) allPhotosArray.get(i3);
                    if (!rr6Var.h()) {
                        chatAttachAlertPhotoLayout.y1 = rr6Var;
                        final int i4 = i3;
                        rr6Var.j(new Runnable() { // from class: x52
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                j22 j22Var2 = chatAttachAlertPhotoLayout2.d;
                                rr6 rr6Var2 = chatAttachAlertPhotoLayout2.y1;
                                rr6 rr6Var3 = rr6Var;
                                if (rr6Var2 == rr6Var3) {
                                    chatAttachAlertPhotoLayout2.y1 = null;
                                    if (j22Var2.W0 || !j22Var2.isShowing() || j22Var2.H1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != rr6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.x1.h(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                d22 d22Var = j22Var.d3;
                if (d22Var != null && d22Var.B0() && (allPhotosArray.get(i3) instanceof rr6)) {
                    rr6 rr6Var2 = (rr6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (rr6Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(rr6Var2, -1);
                    }
                    j22Var.C();
                    j22Var.d3.z0(7, true, true, 0, 0, 0L, j22Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.K1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, atbVar);
                PhotoViewer.r0().U1(j22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = j22Var.W2;
                boolean z4 = j22Var.X2;
                r0.h = i5;
                r0.n = z4;
                if (j22Var.G0 && j22Var.H0) {
                    i2 = 11;
                    if (eVar instanceof ov1) {
                        ov1Var = (ov1) eVar;
                    }
                } else if (j22Var.Z1 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof ov1) {
                        ov1Var = (ov1) eVar;
                    } else if (!j22Var.X0) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!j22Var.d3.x()) {
                    gl.u1(Q.getFragmentView().findFocus());
                    j22Var.j(j22Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof rr6) {
                        ((rr6) obj).a = j22Var.j0().getText();
                    }
                    if (obj instanceof vr6) {
                        ((vr6) obj).I = j22Var.j0().getText();
                    }
                }
                if (j22Var.R0 != null) {
                    j22Var.R0.e = allPhotosArray.get(i3) instanceof rr6 ? ((rr6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof rr6) && ((rr6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof rr6) && chatAttachAlertPhotoLayout.m0((rr6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.I0(i3, false);
                }
                gl.e3(new y52(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, ov1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                gqc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                g51 g51Var = (g51) this.c;
                (!this.b ? g51Var.k : g51Var.j).remove(Long.valueOf(((hdc) this.d).y));
                g51Var.e.run();
                break;
            case 2:
                w91 w91Var = (w91) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    w91Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    w91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new e91(b, w91Var, z3));
                    w91Var.x.clear();
                    w91Var.y = false;
                    w91Var.F = true;
                    w91Var.w.setVisibility(8);
                    w91Var.c.g3.O(true);
                } else {
                    w91Var.getMessagesController().X(new ArrayList(w91Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                w91Var.e0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                l58 l58Var = (l58) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                l58Var.B1();
                l58Var.c1(tL_secureRequiredType, null, null, true, new b48(l58Var, (byte) 4), new e48(l58Var, (byte) 6), z4);
                break;
            case 4:
                ((af1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                ta2 ta2Var = (ta2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                va2 va2Var = ta2Var.a;
                va2Var.F1(tL_username, z5, true);
                va2Var.i3.b0();
                break;
            case 8:
                lh4 lh4Var = (lh4) this.c;
                bh4 bh4Var = (bh4) this.d;
                boolean z6 = this.b;
                short s = bh4Var.j;
                if (s > 0) {
                    lh4Var.E &= ~s;
                } else {
                    (z6 ? lh4Var.G : lh4Var.H).remove(Long.valueOf(bh4Var.h));
                }
                lh4Var.m0();
                lh4Var.C0();
                lh4Var.l0(true);
                if (z6) {
                    lh4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = ue6.M0(2131745785, null);
                    alertDialog$Builder.a.U = ue6.M0(2131747917, "NoMailInstalled");
                    alertDialog$Builder.j(ue6.M0(2131747545, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (q1f.a() && ((Integer) task.getResult()).intValue() == 402) ? t07.t((Context) this.c, (Intent) this.d, this.b).continueWith(new hc((byte) 1), new dt3((byte) 21)) : task;
    }

    public /* synthetic */ ah(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ ah(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
