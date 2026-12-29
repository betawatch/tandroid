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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx3 implements re, sg9, OnCompleteListener, rg9, fu5, um3, jta, qs2, hk6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jx3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ic9 x;
        Bitmap q0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                j15 j15Var = (j15) obj2;
                pb2 pb2Var = (pb2) obj;
                if (z && (x = j15Var.e.x()) != null) {
                    dc7 dc7Var = j15Var.i;
                    byte b2 = 0;
                    if (dc7Var != null && !dc7Var.o1) {
                        dc7Var.o1 = true;
                        x.J(0, false, false);
                        nm.h3(new i15(x, b2));
                        if (dc7Var.n1 || j15Var.i0) {
                            dc7Var.n1 = false;
                            j15Var.i0 = false;
                            try {
                                pb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (pb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) pb2Var.getContext()).z0.c(false);
                            }
                            mm1 delegate = pb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = j15Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.E0(pb2Var, j15Var.g0, videoSize);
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
                lk6 lk6Var = (lk6) obj2;
                gk6 gk6Var = (gk6) obj;
                if (z && !z2 && gk6Var.e != null && (q0 = lk6Var.q0(gk6Var)) != null) {
                    gk6Var.e.a.a(tvg.a(q0));
                    break;
                }
                break;
        }
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // um3
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override // jta
    public final void a(yk6 yk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.I1;
        int i = yk6Var.h.K1;
        iArr[0] = i;
        launchActivity.P0(i);
        lk6 lk6Var = new lk6(2);
        lk6Var.O0(yk6Var.h);
        lk6Var.P0 = new k12((Object) iArr, dc7.E0(yk6Var.h.k), (byte) 8);
        launchActivity.u0(lk6Var);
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
    @Override // hk6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        kk6 kk6Var = (kk6) this.b;
        lk6 lk6Var = (lk6) this.c;
        kk6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(kk6Var.y)) {
            ck6 ck6Var = lk6Var.T;
        }
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).m0((Context) this.c, view, i);
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        nn nnVar;
        byte b = this.a;
        byte b2 = 9;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                f24 f24Var = (f24) obj2;
                Context context = (Context) obj;
                if (!(view instanceof y14) || (nnVar = ((y14) view).a) == null) {
                    break;
                } else {
                    a8 a8Var = new a8(f24Var.getContext(), true, true);
                    a8Var.setItemHeight(48);
                    a8Var.setPadding(nm.M(26.0f), 0, nm.M(26.0f), 0);
                    a8Var.setText(fj6.M0(2131751690, null));
                    a8Var.getTextView().setTextSize(1, 14.4f);
                    a8Var.getTextView().setTypeface(nm.o());
                    a8Var.setOnClickListener(new vh3(f24Var, nnVar, b2));
                    LinearLayout linearLayout = new LinearLayout(context);
                    Drawable mutate = f24Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
                    ane.x(linearLayout, mutate, yle.A8, f24Var.K0, PorterDuff.Mode.MULTIPLY);
                    linearLayout.setBackground(mutate);
                    linearLayout.addView(a8Var);
                    m8 m8Var = new m8(linearLayout, -2, -2);
                    f24Var.z1 = m8Var;
                    m8Var.setClippingEnabled(true);
                    f24Var.z1.g();
                    f24Var.z1.setInputMethodMode(2);
                    f24Var.z1.setSoftInputMode(0);
                    f24Var.z1.setOutsideTouchable(true);
                    f24Var.z1.setAnimationStyle(R.style.PopupAnimation);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    f24Var.z1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - nm.M(49.0f)), iArr[1] - nm.M(52.0f));
                    try {
                        view.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return true;
                    }
                }
            default:
                lk6 lk6Var = (lk6) obj2;
                Context context2 = (Context) obj;
                if (lk6Var.Q0 == 2) {
                    Object I = lk6Var.T.I(i);
                    if (I instanceof gk6) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                        a8 a8Var2 = new a8(0, lk6Var.getResourceProvider(), lk6Var.getParentActivity(), true, true);
                        a8Var2.setMinimumWidth(nm.M(200.0f));
                        a8Var2.k(fj6.M0(2131750353, null), R.drawable.filled_directions, null);
                        a8Var2.setOnClickListener(new wy5(lk6Var, (gk6) I, b2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        fk6 fk6Var = new fk6(lk6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        lk6Var.S0 = fk6Var;
                        fk6Var.setOutsideTouchable(true);
                        lk6Var.S0.setClippingEnabled(true);
                        lk6Var.S0.setInputMethodMode(2);
                        lk6Var.S0.setSoftInputMode(0);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        lk6Var.S0.showAtLocation(view, 48, 0, iArr2[1] - nm.M(52.0f));
                        lk6Var.S0.b();
                        break;
                    }
                }
                break;
        }
        return false;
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
            default:
                if4 if4Var = (if4) obj;
                kp6 kp6Var = ((vm6) obj2).d0;
                if (kp6Var.getParentActivity() != null) {
                    kp6Var.getParentActivity().startActivityForResult(if4Var.h(), ex7.d3);
                    break;
                }
                break;
        }
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        String str = (String) this.b;
        gn4 gn4Var = (gn4) this.c;
        Context context = (Context) vn2Var.b(Context.class);
        String str2 = "";
        switch (gn4Var.a) {
            case 0:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 1:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 2:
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
        return new cc0(str, str2);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                o15 o15Var = (o15) obj2;
                String str = (String) obj;
                o15Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((bn7) arrayList.get(i3)).a;
                    o15Var.e.getSendMessagesHelper().q0(mha.c(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                an3Var.finishFragment();
                xo0.h(j);
                break;
            default:
                l46 l46Var = (l46) obj2;
                an3 an3Var2 = (an3) obj;
                o71 o71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = l46Var.j0;
                    o71 o71Var2 = new o71(((bn7) arrayList.get(i3)).a, 3);
                    arrayList2.add(o71Var2);
                    i3++;
                    o71Var = o71Var2;
                }
                l46Var.h0.h(l46Var.g0, l46Var.j0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, l46Var.g0);
                h46 h46Var = new h46(bundle, an3Var2);
                h46Var.d = l46Var.j0;
                h46Var.h0();
                l46Var.k0.presentFragment(h46Var);
                nm.i3(new va5(h46Var, o71Var, (byte) 28), 150L);
                break;
        }
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ConferenceCall conferenceCall;
        byte b = this.a;
        ze zeVar2 = null;
        byte b2 = 1;
        int i2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((nx3) obj2).a(((wc) obj).getText().toString().trim());
                break;
            case 5:
                em4 em4Var = (em4) obj2;
                sj7 sj7Var = (sj7) obj;
                FiltersSetupActivity filtersSetupActivity = em4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, filtersSetupActivity.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                c7e c7eVar = new c7e();
                c7eVar.id = sj7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(c7eVar, new dp0((Object) em4Var, (Object) zeVar2, (Object) sj7Var, (byte) 25));
                break;
            case 8:
                og5 og5Var = (og5) obj2;
                TLObject tLObject = (TLObject) obj;
                j5 j5Var = og5Var.m1;
                if (!og5Var.c1()) {
                    if (!(tLObject instanceof k2d)) {
                        bxb bxbVar = (bxb) tLObject;
                        mk7.w1(j5Var.a).f0(og5Var.V0(), null, bxbVar, false, false);
                        og5Var.Y0().k(0L, 32, bxbVar, null, null, null);
                        break;
                    } else {
                        k2d k2dVar = (k2d) tLObject;
                        mk7.w1(j5Var.a).e0(og5Var.V0(), k2dVar);
                        og5Var.Y0().k(0L, 32, k2dVar, null, null, null);
                        break;
                    }
                } else {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof k2d)) {
                        k2d k2dVar2 = (k2d) tLObject;
                        conferenceCall.kick(k2dVar2.id);
                        oe2 oe2Var = og5Var.S2;
                        long j = k2dVar2.id;
                        ArrayList arrayList = oe2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            oe2Var.B();
                            ex7.f(oe2Var.C.a).k(ex7.x2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
                        }
                        og5Var.Y0().k(0L, ex7.m1, k2dVar2, null, null, null);
                        break;
                    }
                }
                break;
            case 9:
                lj5 lj5Var = (lj5) obj2;
                lj5Var.y.e((k2d) obj);
                if (lj5Var.f.r.length() > 0) {
                    lj5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 10:
                lj5 lj5Var2 = (lj5) obj2;
                oi2 oi2Var = ((oi2[]) obj)[0];
                if (oi2Var != null && oi2Var.b()) {
                    i2 = 100;
                }
                lj5Var2.y0(i2);
                break;
            case 11:
                ml5 ml5Var = (ml5) obj2;
                tl5 a = tl5.a(ml5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ml5Var.f.O(true);
                break;
            case 14:
                ((LanguageSelectActivity) obj2).m0((cj6) obj);
                break;
            case 16:
                String str = LaunchActivity.I1;
                ((LaunchActivity) obj2).u0((kp6) obj);
                break;
            case 17:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.I1;
                fj6.D0().d(((cj6[]) obj)[0], true, false, launchActivity.S);
                launchActivity.z0(true);
                break;
            case 21:
                kb6 kb6Var = (kb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                kb6Var.dismiss();
                while (i2 < arrayList3.size()) {
                    zud zudVar = new zud();
                    zudVar.channel = mk7.k1((bxb) arrayList3.get(i2));
                    zudVar.username = "";
                    ConnectionsManager.getInstance(kb6Var.a).sendRequest(zudVar, new va6(kb6Var, b2), 64);
                    i2++;
                }
                break;
            case 28:
                ((an6) obj2).K.S1((d8d) ((TLObject) obj), false);
                break;
            default:
                en6 en6Var = (en6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((k8d) obj).email_pattern);
                bundle.putString("password", en6Var.r);
                bundle.putString("requestPhone", en6Var.s);
                bundle.putString("phoneHash", en6Var.w);
                bundle.putString("phoneCode", en6Var.x);
                en6Var.H.a2(7, true, bundle, false);
                break;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    private final void g(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void b(int i, Drawable drawable) {
    }

    private final void d(int i, Drawable drawable) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
