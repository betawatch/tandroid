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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g64 implements OnCompleteListener, we9, vd, vl3, isa, ts2, xe9, bt5, mi6, xzb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vl3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        qi6 qi6Var = (qi6) this.b;
        li6 li6Var = (li6) this.c;
        if (!z || z2 || li6Var.e == null || (i0 = qi6Var.i0(li6Var)) == null) {
            return;
        }
        li6Var.e.a.a(k2e.a(i0));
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
        r2.a.h3.O(true);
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
    @Override // mi6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        pi6 pi6Var = (pi6) this.b;
        qi6 qi6Var = (qi6) this.c;
        pi6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(pi6Var.y)) {
            gi6 gi6Var = qi6Var.Q;
        }
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        qi6 qi6Var = (qi6) this.b;
        Context context = (Context) this.c;
        if (qi6Var.N0 == 2) {
            Object I = qi6Var.Q.I(i);
            if (I instanceof li6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, qi6Var.getResourceProvider(), qi6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(kh6.M0(2131750427, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new ix5(qi6Var, (li6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                ki6 ki6Var = new ki6(qi6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                qi6Var.P0 = ki6Var;
                ki6Var.setOutsideTouchable(true);
                qi6Var.P0.setClippingEnabled(true);
                qi6Var.P0.setInputMethodMode(2);
                qi6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                qi6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                qi6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // isa
    public final void e(dj6 dj6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = dj6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        qi6 qi6Var = new qi6(2);
        qi6Var.G0(dj6Var.h);
        qi6Var.M0 = new q12((Object) iArr, pa7.B0(dj6Var.h.k), (byte) 8);
        launchActivity.t0(qi6Var);
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        String str = (String) this.b;
        hu3 hu3Var = (hu3) this.c;
        Context context = (Context) ao2Var.a(Context.class);
        String str2 = "";
        switch (hu3Var.a) {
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
        return new ib0(str, str2);
    }

    @Override // vd
    public final void m(de deVar, int i) {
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
                uk4 uk4Var = (uk4) obj2;
                di7 di7Var = (di7) obj;
                FiltersSetupActivity filtersSetupActivity = uk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = di7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new no0((Object) uk4Var, (Object) deVar2, (Object) di7Var, (byte) 25));
                break;
            case 5:
                xe5 xe5Var = (xe5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = xe5Var.j1;
                if (xe5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ue2 ue2Var = xe5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ue2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ue2Var.B();
                            dv7.f(ue2Var.C.a).k(dv7.x2, Long.valueOf(ue2Var.c), Long.valueOf(ue2Var.b.id), Boolean.FALSE);
                        }
                        xe5Var.X0().k(0L, dv7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    xi7.s1(k5Var.a).d0(xe5Var.U0(), user2);
                    xe5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    xi7.s1(k5Var.a).e0(xe5Var.U0(), null, chat, false, false);
                    xe5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                ei5 ei5Var = (ei5) obj2;
                ei5Var.y.f((TLRPC.User) obj);
                if (ei5Var.f.r.length() > 0) {
                    ei5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                ei5 ei5Var2 = (ei5) obj2;
                ri2 ri2Var = ((ri2[]) obj)[0];
                if (ri2Var != null && ri2Var.b()) {
                    b4 = 100;
                }
                ei5Var2.q0(b4);
                break;
            case 8:
                jk5 jk5Var = (jk5) obj2;
                qk5 a = qk5.a(jk5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                jk5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((hh6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((nn6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                kh6.D0().d(((hh6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                fa6 fa6Var = (fa6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                fa6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = xi7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(fa6Var.a).sendRequest(tL_channels_updateUsername, new o96(fa6Var, b3), 64);
                }
                break;
            case 23:
                ((fl6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                il6 il6Var = (il6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", il6Var.r);
                bundle.putString("requestPhone", il6Var.s);
                bundle.putString("phoneHash", il6Var.w);
                bundle.putString("phoneCode", il6Var.x);
                il6Var.E.K1(7, true, bundle, false);
                break;
            case 26:
                ((rm6) obj2).u((Context) obj);
                break;
            default:
                mn6 mn6Var = (mn6) obj2;
                ((boolean[]) obj)[0] = true;
                if (mn6Var.o()) {
                    tc tcVar = new tc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    mn6Var.b0 = cancellationTokenSource;
                    Context context = mn6Var.getContext();
                    i2 = ((e) mn6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    g76 g76Var = new g76(mn6Var, cancellationTokenSource, (byte) 29);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    nk0 nk0Var = new nk0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new nw3(runnableArr, (byte) 22));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        njc h = njc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new fv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc(b4), new km4(token, taskCompletionSource, runnableArr, nk0Var, context, g76Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new g64(mn6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(tcVar, new in6(mn6Var)).addOnFailureListener(tcVar, new in6(mn6Var));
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
            case 22:
                ae4 ae4Var = (ae4) obj;
                nn6 nn6Var = ((al6) obj2).a0;
                if (nn6Var.getParentActivity() != null) {
                    nn6Var.getParentActivity().startActivityForResult(ae4Var.h(), dv7.d3);
                    break;
                }
                break;
            case 25:
                ae4 ae4Var2 = (ae4) obj;
                nn6 nn6Var2 = ((dm6) obj2).F;
                if (nn6Var2.getParentActivity() != null && !nn6Var2.getParentActivity().isFinishing()) {
                    nn6Var2.getParentActivity().startActivityForResult(ae4Var2.h(), dv7.d3);
                    break;
                }
                break;
            default:
                mn6 mn6Var = (mn6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = mn6Var.c0;
                if (deVar != null) {
                    deVar.dismiss();
                    mn6Var.c0 = null;
                }
                if (mn6Var.b0 == cancellationTokenSource) {
                    mn6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                tz4 tz4Var = (tz4) obj2;
                String str = (String) obj;
                tz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ll7) arrayList.get(i3)).a;
                    tz4Var.e.getSendMessagesHelper().q0(ofa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                bm3Var.finishFragment();
                go0.h(j);
                break;
            default:
                e36 e36Var = (e36) obj2;
                bm3 bm3Var2 = (bm3) obj;
                d71 d71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = e36Var.g0;
                    d71 d71Var2 = new d71(((ll7) arrayList.get(i3)).a, 3);
                    arrayList2.add(d71Var2);
                    i3++;
                    d71Var = d71Var2;
                }
                e36Var.e0.h(e36Var.d0, e36Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, e36Var.d0);
                a36 a36Var = new a36(bundle, bm3Var2);
                a36Var.d = e36Var.g0;
                a36Var.Z();
                e36Var.h0.presentFragment(a36Var);
                bm.g3(new ui5(a36Var, d71Var, (byte) 20), 150L);
                break;
        }
        return true;
    }

    @Override // xzb
    public final void run() {
        ms6 ms6Var = (ms6) this.b;
        ms6Var.T.set(ms6Var.A((dq4) this.c, ms6Var.N, 0));
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
