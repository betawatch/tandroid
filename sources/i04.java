// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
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
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i04 implements ve, fn9, OnCompleteListener, en9, rz5, sp3, p1b, dv2, rp6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // sp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = r0.M;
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
    
        r2.l0();
        r2.a.j3.O(true);
        r2.h0(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        if (r2.H != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 != null ? r1.M : null) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r2.H = true;
        r0 = r0.T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == null) goto L15;
     */
    @Override // rp6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        up6 up6Var = (up6) this.b;
        vp6 vp6Var = (vp6) this.c;
        up6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(up6Var.y)) {
            lp6 lp6Var = vp6Var.T;
        }
    }

    @Override // p1b
    public final void c(iq6 iq6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = iq6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        vp6 vp6Var = new vp6(2);
        vp6Var.O0(iq6Var.h);
        vp6Var.P0 = new d32((Object) iArr, hh7.E0(iq6Var.h.k), (byte) 8);
        launchActivity.u0(vp6Var);
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).m0((Context) this.c, view, i);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        ao aoVar;
        byte b = this.a;
        byte b2 = 9;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                h54 h54Var = (h54) obj2;
                Context context = (Context) obj;
                if (!(view instanceof a54) || (aoVar = ((a54) view).a) == null) {
                    break;
                } else {
                    c8 c8Var = new c8(h54Var.getContext(), true, true);
                    c8Var.setItemHeight(48);
                    c8Var.setPadding(an.M(26.0f), 0, an.M(26.0f), 0);
                    c8Var.setText(oo6.M0(2131751690, null));
                    c8Var.getTextView().setTextSize(1, 14.4f);
                    c8Var.getTextView().setTypeface(an.o());
                    c8Var.setOnClickListener(new pk3(h54Var, aoVar, b2));
                    LinearLayout linearLayout = new LinearLayout(context);
                    Drawable mutate = h54Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                    hrd.x(linearLayout, mutate, fqd.A8, h54Var.K0, PorterDuff.Mode.MULTIPLY);
                    linearLayout.setBackground(mutate);
                    linearLayout.addView(c8Var);
                    o8 o8Var = new o8(linearLayout, -2, -2);
                    h54Var.z1 = o8Var;
                    o8Var.setClippingEnabled(true);
                    h54Var.z1.g();
                    h54Var.z1.setInputMethodMode(2);
                    h54Var.z1.setSoftInputMode(0);
                    h54Var.z1.setOutsideTouchable(true);
                    h54Var.z1.setAnimationStyle(R.style.PopupAnimation);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    h54Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - an.M(49.0f)), iArr[1] - an.M(52.0f));
                    try {
                        view.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            default:
                vp6 vp6Var = (vp6) obj2;
                Context context2 = (Context) obj;
                if (vp6Var.Q0 == 2) {
                    Object I = vp6Var.T.I(i);
                    if (I instanceof qp6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        c8 c8Var2 = new c8(0, vp6Var.getResourceProvider(), vp6Var.getParentActivity(), true, true);
                        c8Var2.setMinimumWidth(an.M(200.0f));
                        c8Var2.k(oo6.M0(2131750353, null), R.drawable.filled_directions, null);
                        c8Var2.setOnClickListener(new h46(vp6Var, (qp6) I, b2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        pp6 pp6Var = new pp6(vp6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        vp6Var.S0 = pp6Var;
                        pp6Var.setOutsideTouchable(true);
                        vp6Var.S0.setClippingEnabled(true);
                        vp6Var.S0.setInputMethodMode(2);
                        vp6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        vp6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - an.M(52.0f));
                        vp6Var.S0.b();
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        df dfVar2 = null;
        byte b2 = 1;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((m04) obj2).a(((ad) obj).getText().toString().trim());
                break;
            case 5:
                wp4 wp4Var = (wp4) obj2;
                cp7 cp7Var = (cp7) obj;
                FiltersSetupActivity filtersSetupActivity = wp4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    df dfVar3 = new df(3, null, filtersSetupActivity.getParentActivity());
                    dfVar3.m0 = false;
                    dfVar3.show();
                    dfVar2 = dfVar3;
                }
                xad xadVar = new xad();
                xadVar.id = cp7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(xadVar, new aq0((Object) wp4Var, (Object) dfVar2, (Object) cp7Var, (byte) 25));
                break;
            case 8:
                nl5 nl5Var = (nl5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = nl5Var.m1;
                if (!nl5Var.c1()) {
                    if (!(tLObject instanceof TLRPC.User)) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        wp7.w1(k5Var.a).f0(nl5Var.V0(), null, chat, false, false);
                        nl5Var.Y0().k(0L, 32, chat, null, null, null);
                        break;
                    } else {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        wp7.w1(k5Var.a).e0(nl5Var.V0(), user);
                        nl5Var.Y0().k(0L, 32, user, null, null, null);
                        break;
                    }
                } else {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user2 = (TLRPC.User) tLObject;
                        conferenceCall.kick(user2.id);
                        vg2 vg2Var = nl5Var.S2;
                        long j = user2.id;
                        ArrayList arrayList = vg2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            vg2Var.B();
                            q28.f(vg2Var.C.a).k(q28.x2, Long.valueOf(vg2Var.c), Long.valueOf(vg2Var.b.id), Boolean.FALSE);
                        }
                        nl5Var.Y0().k(0L, q28.m1, user2, null, null, null);
                        break;
                    }
                }
                break;
            case 9:
                to5 to5Var = (to5) obj2;
                to5Var.y.g((TLRPC.User) obj);
                if (to5Var.f.r.length() > 0) {
                    to5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 10:
                to5 to5Var2 = (to5) obj2;
                zk2 zk2Var = ((zk2[]) obj)[0];
                if (zk2Var != null && zk2Var.b()) {
                    i2 = 100;
                }
                to5Var2.y0(i2);
                break;
            case 11:
                wq5 wq5Var = (wq5) obj2;
                dr5 a = dr5.a(wq5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                wq5Var.f.O(true);
                break;
            case 14:
                ((LanguageSelectActivity) obj2).r0((lo6) obj);
                break;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((vu6) obj);
                break;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                oo6.D0().d(((lo6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                break;
            case 21:
                ih6 ih6Var = (ih6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ih6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    tyc tycVar = new tyc();
                    tycVar.channel = wp7.k1((TLRPC.Chat) arrayList3.get(i2));
                    tycVar.username = "";
                    ConnectionsManager.getInstance(ih6Var.a).sendRequest(tycVar, new rg6(ih6Var, b2), 64);
                    i2++;
                }
                break;
            case 27:
                ((ms6) obj2).K.S1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            default:
                ps6 ps6Var = (ps6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((chc) obj).email_pattern);
                bundle.putString("password", ps6Var.r);
                bundle.putString("requestPhone", ps6Var.s);
                bundle.putString("phoneHash", ps6Var.w);
                bundle.putString("phoneCode", ps6Var.x);
                ps6Var.H.a2(7, true, bundle, false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            case 26:
                zi4 zi4Var = (zi4) obj;
                vu6 vu6Var = ((hs6) obj2).d0;
                if (vu6Var.getParentActivity() != null) {
                    vu6Var.getParentActivity().startActivityForResult(zi4Var.h(), q28.d3);
                    break;
                }
                break;
            default:
                zi4 zi4Var2 = (zi4) obj;
                vu6 vu6Var2 = ((kt6) obj2).I;
                if (vu6Var2.getParentActivity() != null && !vu6Var2.getParentActivity().isFinishing()) {
                    vu6Var2.getParentActivity().startActivityForResult(zi4Var2.h(), q28.d3);
                    break;
                }
                break;
        }
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                n55 n55Var = (n55) obj2;
                String str = (String) obj;
                n55Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((ls7) arrayList.get(i3)).a;
                    n55Var.e.getSendMessagesHelper().q0(voa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                yp3Var.finishFragment();
                tp0.h(j);
                break;
            default:
                fa6 fa6Var = (fa6) obj2;
                yp3 yp3Var2 = (yp3) obj;
                q81 q81Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = fa6Var.j0;
                    q81 q81Var2 = new q81(((ls7) arrayList.get(i3)).a, 3);
                    arrayList2.add(q81Var2);
                    i3++;
                    q81Var = q81Var2;
                }
                fa6Var.h0.h(fa6Var.g0, fa6Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, fa6Var.g0);
                ba6 ba6Var = new ba6(bundle, yp3Var2);
                ba6Var.d = fa6Var.j0;
                ba6Var.h0();
                fa6Var.k0.presentFragment(ba6Var);
                an.i3(new xe5(ba6Var, q81Var, (byte) 28), 150L);
                break;
        }
        return true;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        byte b = this.a;
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        String str = (String) this.b;
        zq4 zq4Var = (zq4) this.c;
        Context context = (Context) iq2Var.a(Context.class);
        String str2 = "";
        switch (zq4Var.a) {
            case 1:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 2:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 3:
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
        return new sc0(str, str2);
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qi9 x;
        Bitmap q0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                i55 i55Var = (i55) obj2;
                qd2 qd2Var = (qd2) obj;
                if (z && (x = i55Var.e.x()) != null) {
                    hh7 hh7Var = i55Var.i;
                    byte b2 = 0;
                    if (hh7Var != null && !hh7Var.o1) {
                        hh7Var.o1 = true;
                        x.J(0, false, false);
                        an.h3(new h55(x, b2));
                        if (hh7Var.n1 || i55Var.i0) {
                            hh7Var.n1 = false;
                            i55Var.i0 = false;
                            try {
                                qd2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (qd2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) qd2Var.getContext()).z0.c(false);
                            }
                            vn1 delegate = qd2Var.getDelegate();
                            TLRPC.VideoSize videoSize = i55Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.z0(qd2Var, i55Var.g0, videoSize);
                                break;
                            }
                        }
                    } else if (x.e0 < 1) {
                        x.stop();
                        x.J(x.e[0] - 1, false, false);
                        break;
                    }
                }
                break;
            default:
                vp6 vp6Var = (vp6) obj2;
                qp6 qp6Var = (qp6) obj;
                if (z && !z2 && qp6Var.e != null && (q0 = vp6Var.q0(qp6Var)) != null) {
                    qp6Var.e.a.a(pzf.a(q0));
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

    private final void f(int i, Drawable drawable) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
