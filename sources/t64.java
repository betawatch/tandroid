// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_auth_initFirebasePnvLogin;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t64 implements OnCompleteListener, qh9, vd, ku5, im3, gva, ct2, rh9, yj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // im3
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        String str = (String) this.b;
        xu3 xu3Var = (xu3) this.c;
        Context context = (Context) ko2Var.b(Context.class);
        String str2 = "";
        switch (xu3Var.a) {
            case 25:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 26:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 27:
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                str2 = "embedded";
                                break;
                            }
                        } else {
                            str2 = CallAudioDevice.NAME_AUTO;
                            break;
                        }
                    } else {
                        str2 = "watch";
                        break;
                    }
                } else {
                    str2 = "tv";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new jb0(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = r0.J;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r2.y = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r3 = "";
        r2.y = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r0 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r2.c = true;
        r0.setText(r3);
        r0 = r2.e;
        r0.setSelection(r0.getText().length());
        r2.c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.d0();
        r2.a.g3.O(true);
        r2.Z(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        if (r2.E != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 != null ? r1.J : null) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r2.E = true;
        r0 = r0.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == null) goto L15;
     */
    @Override // yj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        bk6 bk6Var = (bk6) this.b;
        ck6 ck6Var = (ck6) this.c;
        bk6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(bk6Var.y)) {
            sj6 sj6Var = ck6Var.Q;
        }
    }

    @Override // gva
    public final void c(pk6 pk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.G1;
        int i = pk6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        ck6 ck6Var = new ck6(2);
        ck6Var.H0(pk6Var.h);
        ck6Var.M0 = new f12((Object) iArr, fc7.E0(pk6Var.h.k), (byte) 8);
        launchActivity.u0(ck6Var);
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        ck6 ck6Var = (ck6) this.b;
        Context context = (Context) this.c;
        if (ck6Var.N0 == 2) {
            Object I = ck6Var.Q.I(i);
            if (I instanceof xj6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, ck6Var.getResourceProvider(), ck6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(wi6.M0(2131750387, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new sy5(ck6Var, (xj6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                wj6 wj6Var = new wj6(ck6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                ck6Var.P0 = wj6Var;
                wj6Var.setOutsideTouchable(true);
                ck6Var.P0.setClippingEnabled(true);
                ck6Var.P0.setInputMethodMode(2);
                ck6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ck6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                ck6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            case 23:
                ne4 ne4Var = (ne4) obj;
                cp6 cp6Var = ((nm6) obj2).a0;
                if (cp6Var.getParentActivity() != null) {
                    cp6Var.getParentActivity().startActivityForResult(ne4Var.h(), xw7.d3);
                    break;
                }
                break;
            case 26:
                ne4 ne4Var2 = (ne4) obj;
                cp6 cp6Var2 = ((qn6) obj2).F;
                if (cp6Var2.getParentActivity() != null && !cp6Var2.getParentActivity().isFinishing()) {
                    cp6Var2.getParentActivity().startActivityForResult(ne4Var2.h(), xw7.d3);
                    break;
                }
                break;
            default:
                bp6 bp6Var = (bp6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = bp6Var.e0;
                if (deVar != null) {
                    deVar.dismiss();
                    bp6Var.e0 = null;
                }
                if (bp6Var.d0 == cancellationTokenSource) {
                    bp6Var.d0 = null;
                    break;
                }
                break;
        }
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                s05 s05Var = (s05) obj2;
                String str = (String) obj;
                s05Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((dn7) arrayList.get(i3)).a;
                    s05Var.e.getSendMessagesHelper().q0(nia.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                om3Var.finishFragment();
                fo0.h(j);
                break;
            default:
                o46 o46Var = (o46) obj2;
                om3 om3Var2 = (om3) obj;
                d71 d71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = o46Var.g0;
                    d71 d71Var2 = new d71(((dn7) arrayList.get(i3)).a, 3);
                    arrayList2.add(d71Var2);
                    i3++;
                    d71Var = d71Var2;
                }
                o46Var.e0.h(o46Var.d0, o46Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, o46Var.d0);
                k46 k46Var = new k46(bundle, om3Var2);
                k46Var.d = o46Var.g0;
                k46Var.Z();
                o46Var.h0.presentFragment(k46Var);
                bm.h3(new ek5(k46Var, d71Var, (byte) 20), 150L);
                break;
        }
        return true;
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        de deVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                fl4 fl4Var = (fl4) obj2;
                vj7 vj7Var = (vj7) obj;
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = vj7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new mo0((Object) fl4Var, (Object) deVar2, (Object) vj7Var, (byte) 25));
                break;
            case 6:
                jg5 jg5Var = (jg5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = jg5Var.j1;
                if (jg5Var.c1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ze2 ze2Var = jg5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ze2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ze2Var.B();
                            xw7.f(ze2Var.C.a).k(xw7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        }
                        jg5Var.Y0().k(0L, xw7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    pk7.u1(k5Var.a).d0(jg5Var.V0(), user2);
                    jg5Var.Y0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    pk7.u1(k5Var.a).e0(jg5Var.V0(), null, chat, false, false);
                    jg5Var.Y0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 7:
                pj5 pj5Var = (pj5) obj2;
                pj5Var.y.g((TLRPC.User) obj);
                if (pj5Var.f.r.length() > 0) {
                    pj5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 8:
                pj5 pj5Var2 = (pj5) obj2;
                dj2 dj2Var = ((dj2[]) obj)[0];
                if (dj2Var != null && dj2Var.b()) {
                    b4 = 100;
                }
                pj5Var2.r0(b4);
                break;
            case 9:
                tl5 tl5Var = (tl5) obj2;
                am5 a = am5.a(tl5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                tl5Var.f.O(true);
                break;
            case 11:
                ((LanguageSelectActivity) obj2).j0((ti6) obj);
                break;
            case 13:
                String str = LaunchActivity.G1;
                ((LaunchActivity) obj2).u0((cp6) obj);
                break;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.G1;
                wi6.D0().d(((ti6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.z0(true);
                break;
            case 18:
                qb6 qb6Var = (qb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                qb6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    tLMethod_channels_updateUsername.channel = pk7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tLMethod_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(qb6Var.a).sendRequest(tLMethod_channels_updateUsername, new za6(qb6Var, b3), 64);
                }
                break;
            case 24:
                ((sm6) obj2).H.L1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 25:
                vm6 vm6Var = (vm6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", vm6Var.r);
                bundle.putString("requestPhone", vm6Var.s);
                bundle.putString("phoneHash", vm6Var.w);
                bundle.putString("phoneCode", vm6Var.x);
                vm6Var.E.T1(7, true, bundle, false);
                break;
            case 27:
                ((fo6) obj2).u((Context) obj);
                break;
            default:
                bp6 bp6Var = (bp6) obj2;
                ((boolean[]) obj)[0] = true;
                if (bp6Var.o()) {
                    tc tcVar = new tc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    bp6Var.d0 = cancellationTokenSource;
                    Context context = bp6Var.getContext();
                    i2 = ((e) bp6Var.j0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    xo6 xo6Var = new xo6(bp6Var, cancellationTokenSource, b4);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    x43 x43Var = new x43(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new dx3(runnableArr, (byte) 22));
                    TLMethod_auth_initFirebasePnvLogin tLMethod_auth_initFirebasePnvLogin = new TLMethod_auth_initFirebasePnvLogin();
                    tLMethod_auth_initFirebasePnvLogin.api_id = l21.d;
                    tLMethod_auth_initFirebasePnvLogin.api_hash = l21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        znc h = znc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tLMethod_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new nv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_auth_initFirebasePnvLogin, new tc(b4), new vm4(token, taskCompletionSource, runnableArr, x43Var, context, xo6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new t64(bp6Var, cancellationTokenSource, (byte) 29)).addOnSuccessListener(tcVar, new vo6(bp6Var)).addOnFailureListener(tcVar, new vo6(bp6Var));
                    break;
                }
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        cd9 x;
        Bitmap i0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                n05 n05Var = (n05) obj2;
                ub2 ub2Var = (ub2) obj;
                if (z && (x = n05Var.e.x()) != null) {
                    fc7 fc7Var = n05Var.i;
                    byte b2 = 0;
                    if (fc7Var != null && !fc7Var.o1) {
                        fc7Var.o1 = true;
                        x.J(0, false, false);
                        bm.g3(new m05(x, b2));
                        if (fc7Var.n1 || n05Var.i0) {
                            fc7Var.n1 = false;
                            n05Var.i0 = false;
                            try {
                                ub2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (ub2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) ub2Var.getContext()).w0.c(false);
                            }
                            fm1 delegate = ub2Var.getDelegate();
                            TLRPC.VideoSize videoSize = n05Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.M(ub2Var, n05Var.g0, videoSize);
                                break;
                            }
                        }
                    } else if (x.b0 < 1) {
                        x.stop();
                        x.J(x.e[0] - 1, false, false);
                        break;
                    }
                }
                break;
            default:
                ck6 ck6Var = (ck6) obj2;
                xj6 xj6Var = (xj6) obj;
                if (z && !z2 && xj6Var.e != null && (i0 = ck6Var.i0(xj6Var)) != null) {
                    xj6Var.e.a.a(j7e.a(i0));
                    break;
                }
                break;
        }
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void a(int i, Drawable drawable) {
    }

    private final void d(int i, Drawable drawable) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
