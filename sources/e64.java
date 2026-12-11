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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e64 implements OnCompleteListener, ne9, ud, ul3, asa, ss2, oe9, at5, li6, szb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ul3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap j0;
        pi6 pi6Var = (pi6) this.b;
        ki6 ki6Var = (ki6) this.c;
        if (!z || z2 || ki6Var.e == null || (j0 = pi6Var.j0(ki6Var)) == null) {
            return;
        }
        ki6Var.e.a.a(d2e.a(j0));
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
    @Override // li6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        oi6 oi6Var = (oi6) this.b;
        pi6 pi6Var = (pi6) this.c;
        oi6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(oi6Var.y)) {
            fi6 fi6Var = pi6Var.Q;
        }
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).f0((Context) this.c, view, i);
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        pi6 pi6Var = (pi6) this.b;
        Context context = (Context) this.c;
        if (pi6Var.N0 == 2) {
            Object I = pi6Var.Q.I(i);
            if (I instanceof ki6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, pi6Var.getResourceProvider(), pi6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(am.M(200.0f));
                c8Var.k(jh6.M0(2131750428, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new gx5(pi6Var, (ki6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                ji6 ji6Var = new ji6(pi6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                pi6Var.P0 = ji6Var;
                ji6Var.setOutsideTouchable(true);
                pi6Var.P0.setClippingEnabled(true);
                pi6Var.P0.setInputMethodMode(2);
                pi6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                pi6Var.P0.showAtLocation(view, 48, 0, iArr[1] - am.M(52.0f));
                pi6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        String str = (String) this.b;
        fu3 fu3Var = (fu3) this.c;
        Context context = (Context) ao2Var.a(Context.class);
        String str2 = "";
        switch (fu3Var.a) {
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

    @Override // asa
    public final void e(cj6 cj6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = cj6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        pi6 pi6Var = new pi6(2);
        pi6Var.H0(cj6Var.h);
        pi6Var.M0 = new m12((Object) iArr, ca7.B0(cj6Var.h.k), (byte) 8);
        launchActivity.t0(pi6Var);
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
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
                zd4 zd4Var = (zd4) obj;
                nn6 nn6Var = ((zk6) obj2).a0;
                if (nn6Var.getParentActivity() != null) {
                    nn6Var.getParentActivity().startActivityForResult(zd4Var.h(), ru7.d3);
                    break;
                }
                break;
            case 25:
                zd4 zd4Var2 = (zd4) obj;
                nn6 nn6Var2 = ((cm6) obj2).F;
                if (nn6Var2.getParentActivity() != null && !nn6Var2.getParentActivity().isFinishing()) {
                    nn6Var2.getParentActivity().startActivityForResult(zd4Var2.h(), ru7.d3);
                    break;
                }
                break;
            default:
                mn6 mn6Var = (mn6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                ce ceVar = mn6Var.c0;
                if (ceVar != null) {
                    ceVar.dismiss();
                    mn6Var.c0 = null;
                }
                if (mn6Var.b0 == cancellationTokenSource) {
                    mn6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        ce ceVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                tk4 tk4Var = (tk4) obj2;
                qh7 qh7Var = (qh7) obj;
                FiltersSetupActivity filtersSetupActivity = tk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ce ceVar3 = new ce(3, null, filtersSetupActivity.getParentActivity());
                    ceVar3.j0 = false;
                    ceVar3.show();
                    ceVar2 = ceVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qh7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0((Object) tk4Var, (Object) ceVar2, (Object) qh7Var, (byte) 25));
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
                        te2 te2Var = xe5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = te2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            te2Var.B();
                            ru7.f(te2Var.C.a).k(ru7.x2, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
                        }
                        xe5Var.X0().k(0L, ru7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    li7.s1(k5Var.a).d0(xe5Var.U0(), user2);
                    xe5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    li7.s1(k5Var.a).e0(xe5Var.U0(), null, chat, false, false);
                    xe5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                ei5 ei5Var = (ei5) obj2;
                ei5Var.y.g((TLRPC.User) obj);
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
                ei5Var2.r0(b4);
                break;
            case 8:
                ik5 ik5Var = (ik5) obj2;
                pk5 a = pk5.a(ik5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ik5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).k0((gh6) obj);
                break;
            case 12:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((nn6) obj);
                break;
            case 14:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                jh6.D0().d(((gh6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                da6 da6Var = (da6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                da6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = li7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(da6Var.a).sendRequest(tL_channels_updateUsername, new m96(da6Var, b3), 64);
                }
                break;
            case 23:
                ((el6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                hl6 hl6Var = (hl6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", hl6Var.r);
                bundle.putString("requestPhone", hl6Var.s);
                bundle.putString("phoneHash", hl6Var.w);
                bundle.putString("phoneCode", hl6Var.x);
                hl6Var.E.L1(7, true, bundle, false);
                break;
            case 26:
                ((qm6) obj2).u((Context) obj);
                break;
            default:
                mn6 mn6Var = (mn6) obj2;
                ((boolean[]) obj)[0] = true;
                if (mn6Var.o()) {
                    sc scVar = new sc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    mn6Var.b0 = cancellationTokenSource;
                    Context context = mn6Var.getContext();
                    i2 = ((e) mn6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    jn6 jn6Var = new jn6(mn6Var, cancellationTokenSource, b4);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    ok0 ok0Var = new ok0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new lw3(runnableArr, (byte) 22));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        djc h = djc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new dv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new sc(b4), new km4(token, taskCompletionSource, runnableArr, ok0Var, context, jn6Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(scVar, new e64(mn6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(scVar, new hn6(mn6Var)).addOnFailureListener(scVar, new hn6(mn6Var));
                    break;
                }
                break;
        }
    }

    @Override // szb
    public final void run() {
        ls6 ls6Var = (ls6) this.b;
        ls6Var.T.set(ls6Var.A((bq4) this.c, ls6Var.N, 0));
    }

    @Override // ul3
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                rz4 rz4Var = (rz4) obj2;
                String str = (String) obj;
                rz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((yk7) arrayList.get(i3)).a;
                    rz4Var.e.getSendMessagesHelper().q0(gfa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                am3Var.finishFragment();
                ho0.h(j);
                break;
            default:
                c36 c36Var = (c36) obj2;
                am3 am3Var2 = (am3) obj;
                d71 d71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = c36Var.g0;
                    d71 d71Var2 = new d71(((yk7) arrayList.get(i3)).a, 3);
                    arrayList2.add(d71Var2);
                    i3++;
                    d71Var = d71Var2;
                }
                c36Var.e0.h(c36Var.d0, c36Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, c36Var.d0);
                y26 y26Var = new y26(bundle, am3Var2);
                y26Var.d = c36Var.g0;
                y26Var.a0();
                c36Var.h0.presentFragment(y26Var);
                am.g3(new ti5(y26Var, d71Var, (byte) 20), 150L);
                break;
        }
        return true;
    }

    @Override // ul3
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
