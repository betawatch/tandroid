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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements fd, sd9, ga9, Continuation, wu2, NativeLifecycleLock.NativePointerCallable, zac {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // sd9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (i31) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // wu2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = ef7.s1(launchActivity.P).Y1(user.id);
        yoc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // zac
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        sya syaVar = (sya) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(syaVar.a).sendRequest(gettmppassword, new mwa(syaVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // ga9
    public final void h(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        trb trbVar = (trb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (chatAttachAlertPhotoLayout.w0) {
            boolean z = s12Var.P1;
            e eVar = s12Var.Z1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof nu4)) {
                return;
            }
            b62 b62Var = chatAttachAlertPhotoLayout.H;
            try {
                if (b62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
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
                boolean z2 = b62Var.f;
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
                cv1 cv1Var = null;
                if (chatAttachAlertPhotoLayout.l1) {
                    if (i3 == 0) {
                        if (!(view instanceof qb0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.v0((qb0) view, null, 0L);
                        s12Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof uq6) {
                    final uq6 uq6Var = (uq6) allPhotosArray.get(i3);
                    if (!uq6Var.h()) {
                        chatAttachAlertPhotoLayout.o1 = uq6Var;
                        final int i4 = i3;
                        uq6Var.j(new Runnable() { // from class: f52
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                s12 s12Var2 = chatAttachAlertPhotoLayout2.b;
                                uq6 uq6Var2 = chatAttachAlertPhotoLayout2.o1;
                                uq6 uq6Var3 = uq6Var;
                                if (uq6Var2 == uq6Var3) {
                                    chatAttachAlertPhotoLayout2.o1 = null;
                                    if (s12Var2.P1 || !s12Var2.isShowing() || s12Var2.v2 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != uq6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.n1.h(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                q12 q12Var = s12Var.W3;
                if (q12Var != null && q12Var.O0() && (allPhotosArray.get(i3) instanceof uq6)) {
                    uq6 uq6Var2 = (uq6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (uq6Var2 != null) {
                        chatAttachAlertPhotoLayout.Q(uq6Var2, -1);
                    }
                    s12Var.F0();
                    s12Var.W3.H0(7, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.y1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, trbVar);
                PhotoViewer.r0().U1(s12Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = s12Var.P3;
                boolean z4 = s12Var.Q3;
                r0.h = i5;
                r0.n = z4;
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
                if (!s12Var.W3.J()) {
                    hl.u1(Q.getFragmentView().findFocus());
                    hl.u1(s12Var.c.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof uq6) {
                        ((uq6) obj).a = s12Var.V0().getText();
                    }
                    if (obj instanceof yq6) {
                        ((yq6) obj).I = s12Var.V0().getText();
                    }
                }
                if (s12Var.K1 != null) {
                    s12Var.K1.e = allPhotosArray.get(i3) instanceof uq6 ? ((uq6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof uq6) && ((uq6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof uq6) && chatAttachAlertPhotoLayout.Z((uq6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.t0(i3, false);
                }
                hl.e3(new g52(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, cv1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (m0f.a() && ((Integer) task.getResult()).intValue() == 402) ? vz6.d((Context) this.c, (Intent) this.d, this.b).continueWith(new ic((byte) 1), new js3((byte) 21)) : task;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                yoc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                v41 v41Var = (v41) this.c;
                (!this.b ? v41Var.k : v41Var.j).remove(Long.valueOf(((acc) this.d).y));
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
                k91Var.d0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                g48 g48Var = (g48) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                g48Var.A1();
                g48Var.b1(tL_secureRequiredType, null, null, true, new x28(g48Var, (byte) 4), new a38(g48Var, (byte) 6), z4);
                break;
            case 4:
                ((oe1) this.c).a.n0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                z92 z92Var = (z92) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                ba2 ba2Var = z92Var.a;
                ba2Var.C1(tL_username, z5, true);
                ba2Var.i3.a0();
                break;
            case 8:
                qg4 qg4Var = (qg4) this.c;
                hg4 hg4Var = (hg4) this.d;
                boolean z6 = this.b;
                short s = hg4Var.j;
                if (s > 0) {
                    qg4Var.E &= ~s;
                } else {
                    (z6 ? qg4Var.G : qg4Var.H).remove(Long.valueOf(hg4Var.h));
                }
                qg4Var.l0();
                qg4Var.B0();
                qg4Var.k0(true);
                if (z6) {
                    qg4Var.s0(1, false);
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
                    alertDialog$Builder.a.S = xd6.M0(2131745790, null);
                    alertDialog$Builder.a.U = xd6.M0(2131747922, "NoMailInstalled");
                    alertDialog$Builder.j(xd6.M0(2131747550, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    public /* synthetic */ bh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ bh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
