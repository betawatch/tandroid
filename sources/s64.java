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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s64 implements OnCompleteListener, pf9, vd, vt5, hm3, jta, et2, qf9, hj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // hm3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        String str = (String) this.b;
        tu3 tu3Var = (tu3) this.c;
        Context context = (Context) mo2Var.a(Context.class);
        String str2 = "";
        switch (tu3Var.a) {
            case 26:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 27:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 28:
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

    @Override // jta
    public final void a(yj6 yj6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = yj6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        lj6 lj6Var = new lj6(2);
        lj6Var.H0(yj6Var.h);
        lj6Var.M0 = new m12((Object) iArr, xa7.B0(yj6Var.h.k), (byte) 8);
        launchActivity.t0(lj6Var);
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
    
        r2.e0();
        r2.a.h3.O(true);
        r2.a0(true);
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
    @Override // hj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        kj6 kj6Var = (kj6) this.b;
        lj6 lj6Var = (lj6) this.c;
        kj6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(kj6Var.y)) {
            bj6 bj6Var = lj6Var.Q;
        }
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        lj6 lj6Var = (lj6) this.b;
        Context context = (Context) this.c;
        if (lj6Var.N0 == 2) {
            Object I = lj6Var.Q.I(i);
            if (I instanceof gj6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, lj6Var.getResourceProvider(), lj6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(fi6.M0(2131750424, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new cy5(lj6Var, (gj6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                fj6 fj6Var = new fj6(lj6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                lj6Var.P0 = fj6Var;
                fj6Var.setOutsideTouchable(true);
                lj6Var.P0.setClippingEnabled(true);
                lj6Var.P0.setInputMethodMode(2);
                lj6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                lj6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                lj6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).f0((Context) this.c, view, i);
    }

    @Override // vd
    public final void o(de deVar, int i) {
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
                ni7 ni7Var = (ni7) obj;
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ni7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0((Object) fl4Var, (Object) deVar2, (Object) ni7Var, (byte) 25));
                break;
            case 6:
                sf5 sf5Var = (sf5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = sf5Var.j1;
                if (sf5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ze2 ze2Var = sf5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ze2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ze2Var.B();
                            ov7.f(ze2Var.C.a).k(ov7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        }
                        sf5Var.X0().k(0L, ov7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ij7.s1(k5Var.a).d0(sf5Var.U0(), user2);
                    sf5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ij7.s1(k5Var.a).e0(sf5Var.U0(), null, chat, false, false);
                    sf5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 7:
                zi5 zi5Var = (zi5) obj2;
                zi5Var.y.e((TLRPC.User) obj);
                if (zi5Var.f.r.length() > 0) {
                    zi5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 8:
                zi5 zi5Var2 = (zi5) obj2;
                dj2 dj2Var = ((dj2[]) obj)[0];
                if (dj2Var != null && dj2Var.b()) {
                    b4 = 100;
                }
                zi5Var2.r0(b4);
                break;
            case 9:
                dl5 dl5Var = (dl5) obj2;
                kl5 a = kl5.a(dl5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                dl5Var.f.O(true);
                break;
            case 11:
                ((LanguageSelectActivity) obj2).k0((ci6) obj);
                break;
            case 13:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((io6) obj);
                break;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                fi6.D0().d(((ci6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 18:
                za6 za6Var = (za6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                za6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ij7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(za6Var.a).sendRequest(tL_channels_updateUsername, new ia6(za6Var, b3), 64);
                }
                break;
            case 24:
                ((am6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 25:
                dm6 dm6Var = (dm6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", dm6Var.r);
                bundle.putString("requestPhone", dm6Var.s);
                bundle.putString("phoneHash", dm6Var.w);
                bundle.putString("phoneCode", dm6Var.x);
                dm6Var.E.L1(7, true, bundle, false);
                break;
            case 27:
                ((mn6) obj2).u((Context) obj);
                break;
            default:
                ho6 ho6Var = (ho6) obj2;
                ((boolean[]) obj)[0] = true;
                if (ho6Var.o()) {
                    tc tcVar = new tc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    ho6Var.b0 = cancellationTokenSource;
                    Context context = ho6Var.getContext();
                    i2 = ((e) ho6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    x76 x76Var = new x76(ho6Var, cancellationTokenSource, (byte) 29);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    b53 b53Var = new b53(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ex3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        wkc h = wkc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new qv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc(b4), new ym4(token, taskCompletionSource, runnableArr, b53Var, context, x76Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new s64(ho6Var, cancellationTokenSource, (byte) 29)).addOnSuccessListener(tcVar, new do6(ho6Var)).addOnFailureListener(tcVar, new do6(ho6Var));
                    break;
                }
                break;
        }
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
                io6 io6Var = ((vl6) obj2).a0;
                if (io6Var.getParentActivity() != null) {
                    io6Var.getParentActivity().startActivityForResult(ne4Var.h(), ov7.d3);
                    break;
                }
                break;
            case 26:
                ne4 ne4Var2 = (ne4) obj;
                io6 io6Var2 = ((ym6) obj2).F;
                if (io6Var2.getParentActivity() != null && !io6Var2.getParentActivity().isFinishing()) {
                    io6Var2.getParentActivity().startActivityForResult(ne4Var2.h(), ov7.d3);
                    break;
                }
                break;
            default:
                ho6 ho6Var = (ho6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = ho6Var.c0;
                if (deVar != null) {
                    deVar.dismiss();
                    ho6Var.c0 = null;
                }
                if (ho6Var.b0 == cancellationTokenSource) {
                    ho6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                h05 h05Var = (h05) obj2;
                String str = (String) obj;
                h05Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((vl7) arrayList.get(i3)).a;
                    h05Var.e.getSendMessagesHelper().q0(lga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                nm3Var.finishFragment();
                ho0.h(j);
                break;
            default:
                y36 y36Var = (y36) obj2;
                nm3 nm3Var2 = (nm3) obj;
                g71 g71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = y36Var.g0;
                    g71 g71Var2 = new g71(((vl7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g71Var2);
                    i3++;
                    g71Var = g71Var2;
                }
                y36Var.e0.h(y36Var.d0, y36Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, y36Var.d0);
                u36 u36Var = new u36(bundle, nm3Var2);
                u36Var.d = y36Var.g0;
                u36Var.a0();
                y36Var.h0.presentFragment(u36Var);
                bm.g3(new pj5(u36Var, g71Var, (byte) 19), 150L);
                break;
        }
        return true;
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ab9 y;
        Bitmap j0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                e05 e05Var = (e05) obj2;
                vb2 vb2Var = (vb2) obj;
                if (z && (y = e05Var.e.y()) != null) {
                    xa7 xa7Var = e05Var.i;
                    byte b2 = 0;
                    if (xa7Var != null && !xa7Var.o1) {
                        xa7Var.o1 = true;
                        y.J(0, false, false);
                        bm.f3(new d05(y, b2));
                        if (xa7Var.n1 || e05Var.i0) {
                            xa7Var.n1 = false;
                            e05Var.i0 = false;
                            try {
                                vb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (vb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) vb2Var.getContext()).w0.c(false);
                            }
                            im1 delegate = vb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = e05Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.M(vb2Var, e05Var.g0, videoSize);
                                break;
                            }
                        }
                    } else if (y.b0 < 1) {
                        y.stop();
                        y.J(y.e[0] - 1, false, false);
                        break;
                    }
                }
                break;
            default:
                lj6 lj6Var = (lj6) obj2;
                gj6 gj6Var = (gj6) obj;
                if (z && !z2 && gj6Var.e != null && (j0 = lj6Var.j0(gj6Var)) != null) {
                    gj6Var.e.a.a(v3e.a(j0));
                    break;
                }
                break;
        }
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        byte b = this.a;
        return false;
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    private final void f(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
