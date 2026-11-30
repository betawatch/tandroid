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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah implements ed, lc9, a99, Continuation, uu2, NativeLifecycleLock.NativePointerCallable, s9c {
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

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // lc9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (i31) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // uu2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = ce7.s1(launchActivity.P).Y1(user.id);
        pnc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // a99
    public final void d(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        kqb kqbVar = (kqb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.w1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (chatAttachAlertPhotoLayout.w0) {
            boolean z = s12Var.P1;
            e eVar = s12Var.Z1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof gu4)) {
                return;
            }
            a62 a62Var = chatAttachAlertPhotoLayout.H;
            try {
                if (a62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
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
                boolean z2 = a62Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.N0) {
                    chatAttachAlertPhotoLayout.k0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                    chatAttachAlertPhotoLayout.k0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.N0) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && z3) {
                    i3--;
                }
                cv1 cv1Var = null;
                if (chatAttachAlertPhotoLayout.h1) {
                    if (i3 == 0) {
                        if (!(view instanceof qb0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.t0((qb0) view, null, 0L);
                        s12Var.dismiss();
                    }
                    i3--;
                }
                ArrayList<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof rp6) {
                    final rp6 rp6Var = (rp6) allPhotosArray.get(i3);
                    if (!rp6Var.i()) {
                        chatAttachAlertPhotoLayout.k1 = rp6Var;
                        final int i4 = i3;
                        rp6Var.k(new Runnable() { // from class: f52
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                s12 s12Var2 = chatAttachAlertPhotoLayout2.b;
                                rp6 rp6Var2 = chatAttachAlertPhotoLayout2.k1;
                                rp6 rp6Var3 = rp6Var;
                                if (rp6Var2 == rp6Var3) {
                                    chatAttachAlertPhotoLayout2.k1 = null;
                                    if (s12Var2.P1 || !s12Var2.isShowing() || s12Var2.v2 != chatAttachAlertPhotoLayout2 || PhotoViewer.q0().V0()) {
                                        return;
                                    }
                                    ArrayList<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != rp6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.j1.d(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                q12 q12Var = s12Var.W3;
                if (q12Var != null && q12Var.E0() && (allPhotosArray.get(i3) instanceof rp6)) {
                    rp6 rp6Var2 = (rp6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (rp6Var2 != null) {
                        chatAttachAlertPhotoLayout.Q(rp6Var2, -1);
                    }
                    s12Var.F0();
                    s12Var.W3.z0(7, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.u1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.q0().T1(null, Q, kqbVar);
                PhotoViewer.q0().U1(s12Var);
                PhotoViewer q0 = PhotoViewer.q0();
                int i5 = s12Var.P3;
                boolean z4 = s12Var.Q3;
                q0.h = i5;
                q0.n = z4;
                if (s12Var.z1 && s12Var.A1) {
                    i2 = 11;
                    if (eVar instanceof cv1) {
                        cv1Var = (cv1) eVar;
                    }
                } else if (s12Var.N2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof cv1) {
                        cv1Var = (cv1) eVar;
                    } else if (!s12Var.Q1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!s12Var.W3.o()) {
                    gl.u1(Q.getFragmentView().findFocus());
                    gl.u1(s12Var.c.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof rp6) {
                        ((rp6) obj).a = s12Var.V0().getText();
                    }
                    if (obj instanceof vp6) {
                        ((vp6) obj).I = s12Var.V0().getText();
                    }
                }
                if (s12Var.K1 != null) {
                    s12Var.K1.e = allPhotosArray.get(i3) instanceof rp6 ? ((rp6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof rp6) && ((rp6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof rp6) && chatAttachAlertPhotoLayout.X((rp6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.r0(i3, false);
                }
                gl.e3(new g52(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, cv1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // s9c
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        kxa kxaVar = (kxa) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(kxaVar.a).sendRequest(gettmppassword, new eva(kxaVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (pye.a() && ((Integer) task.getResult()).intValue() == 402) ? uy6.e((Context) this.c, (Intent) this.d, this.b).continueWith(new hc((byte) 1), new bv3((byte) 19)) : task;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                pnc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                v41 v41Var = (v41) this.c;
                (!this.b ? v41Var.k : v41Var.j).remove(Long.valueOf(((tac) this.d).y));
                v41Var.e.run();
                break;
            case 2:
                k91 k91Var = (k91) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    k91Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    k91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new s81(b, k91Var, z3));
                    k91Var.x.clear();
                    k91Var.y = false;
                    k91Var.F = true;
                    k91Var.w.setVisibility(8);
                    k91Var.c.g3.O(true);
                } else {
                    k91Var.getMessagesController().X(new ArrayList(k91Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                k91Var.c0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                z28 z28Var = (z28) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                z28Var.A1();
                z28Var.b1(tL_secureRequiredType, null, null, true, new q18(z28Var, (byte) 4), new t18(z28Var, (byte) 6), z4);
                break;
            case 4:
                ((oe1) this.c).a.m0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                y92 y92Var = (y92) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                aa2 aa2Var = y92Var.a;
                aa2Var.C1(tL_username, z5, true);
                aa2Var.i3.Z();
                break;
            case 8:
                kg4 kg4Var = (kg4) this.c;
                bg4 bg4Var = (bg4) this.d;
                boolean z6 = this.b;
                short s = bg4Var.j;
                if (s > 0) {
                    kg4Var.E &= ~s;
                } else {
                    (z6 ? kg4Var.G : kg4Var.H).remove(Long.valueOf(bg4Var.h));
                }
                kg4Var.k0();
                kg4Var.B0();
                kg4Var.j0(true);
                if (z6) {
                    kg4Var.r0(1, false);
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
                    alertDialog$Builder.a.S = sc6.M0(2131745790, null);
                    alertDialog$Builder.a.U = sc6.M0(2131747922, "NoMailInstalled");
                    alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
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

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
