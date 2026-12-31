// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv7 implements hb9, te, dx7, wjf, yff, kd1, qx4, NativeLifecycleLock.NativePointerCallable, v86, re8, sd8, OnSuccessListener, sm0, ka4, n8, lx7, sjf, mn6, r26 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        hm8 hm8Var = (hm8) this.b;
        kpa kpaVar = hm8Var.f;
        ds4.d(kpaVar, hm8Var.L.e);
        int i2 = ave.u6;
        wu1 wu1Var = hm8Var.d;
        kpaVar.setTextColor(en2.f(hm8Var.M.e, ave.u0(i2, wu1Var.getResourceProvider()), ave.u0(ave.j7, wu1Var.getResourceProvider())));
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
        ut5 J0 = pm.J0(qbgVar, false);
        premiumPreviewFragment.s0 = J0;
        premiumPreviewFragment.a.setPadding(0, J0.b, 0, pm.M(48.0f) + premiumPreviewFragment.s0.d);
        rb9 rb9Var = premiumPreviewFragment.a;
        ut5 ut5Var = premiumPreviewFragment.s0;
        pm.A3(rb9Var, ut5Var.a, 0, ut5Var.c, 0);
        zq8 zq8Var = premiumPreviewFragment.Y;
        ut5 ut5Var2 = premiumPreviewFragment.s0;
        zq8Var.setPadding(ut5Var2.a, 0, ut5Var2.c, 0);
        FrameLayout frameLayout = premiumPreviewFragment.N;
        if (frameLayout != null) {
            int i = premiumPreviewFragment.s0.a;
            int M = pm.M(14.0f);
            ut5 ut5Var3 = premiumPreviewFragment.s0;
            frameLayout.setPadding(i, M, ut5Var3.c, ut5Var3.d);
        }
        return qbg.b;
    }

    @Override // mn6
    public final boolean b(nn6 nn6Var, boolean z) {
        st stVar = (st) this.b;
        if (!z) {
            return true;
        }
        ((xs8) stVar.e).e0((Long) nn6Var.getTag(), nn6Var);
        return true;
    }

    @Override // n8
    public final void c() {
        ((sn8) this.b).e();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // sd8
    public final void d(int i, int i2) {
        ge8 ge8Var = (ge8) ((st) this.b).e;
        if (i == ge8Var.b) {
            ge8Var.K = i2;
        } else if (i == ge8Var.r) {
            ge8Var.T = i2;
        } else if (i == ge8Var.d) {
            ge8Var.M = i2;
        } else if (i == ge8Var.c) {
            ge8Var.L = i2;
        } else if (i == ge8Var.f) {
            ge8Var.N = i2;
        } else if (i == ge8Var.e) {
            ge8Var.O = i2;
        } else if (i == ge8Var.w) {
            ge8Var.V = i2;
        } else if (i == ge8Var.s) {
            ge8Var.U = i2;
        } else if (i == ge8Var.x) {
            ge8Var.W = i2;
        } else if (i == ge8Var.y) {
            ge8Var.b0 = i2;
        } else if (i == ge8Var.h) {
            ge8Var.P = i2;
        } else if (i == ge8Var.n) {
            ge8Var.Q = i2;
        }
        ci4 ci4Var = ge8Var.p0;
        if (ci4Var != null) {
            ci4Var.b(true, false, false);
        }
        ge8Var.g();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        ov7 ov7Var = (ov7) this.b;
        if (view instanceof nv7) {
            nv7 nv7Var = (nv7) view;
            ov7Var.j0(nv7Var.e);
            nv7Var.performHapticFeedback(0);
        }
        return false;
    }

    @Override // kd1
    public final long get() {
        return ((lh3) this.b).G();
    }

    @Override // sjf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((ts8) this.b).d;
        if (num.intValue() != 0) {
            return rf6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return rf6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            fn2 fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
            float M = pm.M(2.0f);
            float M2 = pm.M(1.0f);
            fn2Var.r = M;
            fn2Var.s = M2;
            spannableString.setSpan(fn2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) rf6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // v86
    public final void i() {
        ((fc8) this.b).y0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        Bundle bundle = null;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                xz7 xz7Var = (xz7) obj3;
                aff affVar = (aff) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i2 = affVar.d;
                if (i2 == -1) {
                    boolean z = !xz7Var.f;
                    xz7Var.f = z;
                    ((vre) view).setChecked(z);
                    xz7Var.b.j3.O(true);
                    xz7Var.f0(true);
                    break;
                } else if (i2 == -2) {
                    xz7 xz7Var2 = new xz7(bundle);
                    xz7Var2.r = xz7Var.e;
                    xz7Var2.n = new i75((Object) xz7Var, (Object) view, (byte) 18);
                    xz7Var.presentFragment(xz7Var2);
                    break;
                } else if (affVar.a == 5 && i2 >= 0 && i2 < ((ArrayList[]) xz7Var.r).length) {
                    if (!rf6.a0 ? floatValue < view.getMeasuredWidth() - pm.M(76.0f) : floatValue > pm.M(76.0f)) {
                        int i3 = (affVar.d + 6) % 7;
                        int i4 = 0;
                        for (int i5 = 0; i5 < ((ArrayList[]) xz7Var.r)[i3].size(); i5++) {
                            if (((wz7) ((ArrayList[]) xz7Var.r)[i3].get(i5)).b > i4) {
                                i4 = ((wz7) ((ArrayList[]) xz7Var.r)[i3].get(i5)).b;
                            }
                        }
                        int max = Math.max(0, i4 - 1439);
                        int i6 = (affVar.d + 1) % 7;
                        int i7 = 1440;
                        for (int i8 = 0; i8 < ((ArrayList[]) xz7Var.r)[i6].size(); i8++) {
                            if (((wz7) ((ArrayList[]) xz7Var.r)[i6].get(i8)).a < i7) {
                                i7 = ((wz7) ((ArrayList[]) xz7Var.r)[i6].get(i8)).a;
                            }
                        }
                        int i9 = i7 + 1439;
                        CharSequence charSequence = affVar.m;
                        ArrayList arrayList = ((ArrayList[]) xz7Var.r)[affVar.d];
                        int i10 = 0;
                        for (int i11 = 0; i11 < 7; i11++) {
                            ArrayList arrayList2 = ((ArrayList[]) xz7Var.r)[i11];
                            if (arrayList2 != null) {
                                i10 = Math.max(1, arrayList2.size()) + i10;
                            }
                        }
                        zz7 zz7Var = new zz7(charSequence, arrayList, max, i9, 28 - i10);
                        zz7Var.f = new sr7(xz7Var, (byte) 8);
                        zz7Var.h = new dr7(xz7Var, affVar, (byte) 17);
                        xz7Var.presentFragment(zz7Var);
                        break;
                    } else {
                        if (((ArrayList[]) xz7Var.r)[affVar.d].isEmpty()) {
                            ((iu7) view).setChecked(true);
                            ((ArrayList[]) xz7Var.r)[affVar.d].add(new wz7(0, 1439));
                            xz7Var.e0(affVar.d);
                        } else {
                            ((ArrayList[]) xz7Var.r)[affVar.d].clear();
                            ((iu7) view).setChecked(false);
                        }
                        ((iu7) view).setValue(xz7.l0(((ArrayList[]) xz7Var.r)[affVar.d]));
                        xz7Var.f0(true);
                        break;
                    }
                }
                break;
            case 4:
                final zz7 zz7Var2 = (zz7) obj3;
                aff affVar2 = (aff) obj;
                final View view2 = (View) obj2;
                int i12 = zz7Var2.c;
                int i13 = zz7Var2.d;
                ArrayList arrayList3 = zz7Var2.b;
                int i14 = affVar2.d;
                if (i14 == -1) {
                    zz7Var2.r = !zz7Var2.r;
                    arrayList3.clear();
                    if (zz7Var2.r) {
                        arrayList3.add(new wz7(0, 1439));
                    }
                    vre vreVar = (vre) view2;
                    boolean z2 = zz7Var2.r;
                    affVar2.e = z2;
                    vreVar.setChecked(z2);
                    boolean z3 = zz7Var2.r;
                    vreVar.b(ave.v0(null, z3 ? ave.Z5 : ave.Y5, false), z3);
                    zz7Var2.n.j3.O(true);
                    sr7 sr7Var = zz7Var2.f;
                    if (sr7Var != null) {
                        sr7Var.run();
                        break;
                    }
                } else if (i14 == -2) {
                    if (arrayList3.isEmpty() || zz7Var2.e0()) {
                        if (zz7Var2.e0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i13 - 1, i12);
                        arrayList3.add(new wz7(j, Utilities.j(1200, i13, j + 1)));
                    } else {
                        int i15 = ((wz7) c50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i15 + 30, i13 - 1, i12);
                        arrayList3.add(new wz7(j2, Utilities.j((i15 + 1560) / 2, i13, j2 + 1)));
                    }
                    sr7 sr7Var2 = zz7Var2.f;
                    if (sr7Var2 != null) {
                        sr7Var2.run();
                    }
                    zz7Var2.n.j3.O(true);
                    break;
                } else if (affVar2.a == 3 && (i = i14 / 3) >= 0 && i < arrayList3.size()) {
                    int i16 = i - 1;
                    wz7 wz7Var = i16 >= 0 ? (wz7) arrayList3.get(i16) : null;
                    final wz7 wz7Var2 = (wz7) arrayList3.get(i);
                    int i17 = i + 1;
                    wz7 wz7Var3 = i17 < arrayList3.size() ? (wz7) arrayList3.get(i17) : null;
                    int i18 = affVar2.d % 3;
                    if (i18 == 0) {
                        Activity parentActivity = zz7Var2.getParentActivity();
                        String M0 = rf6.M0(2131752693, null);
                        int i19 = wz7Var2.a;
                        if (wz7Var != null) {
                            i12 = wz7Var.b + 1;
                        }
                        int i20 = wz7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        sk.U(parentActivity, M0, i19, i12, i20, new yjf() { // from class: yz7
                            @Override // yjf
                            public final void a(Object obj4) {
                                byte b3 = objArr2;
                                wz7 wz7Var4 = wz7Var2;
                                View view3 = view2;
                                zz7 zz7Var3 = zz7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean f0 = zz7Var3.f0();
                                        int intValue = num.intValue();
                                        wz7Var4.a = intValue;
                                        ((rre) view3).w(wz7.a(intValue), true);
                                        if (f0 != zz7Var3.f0()) {
                                            zz7Var3.n.j3.O(true);
                                        }
                                        sr7 sr7Var3 = zz7Var3.f;
                                        if (sr7Var3 != null) {
                                            sr7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean f02 = zz7Var3.f0();
                                        int intValue2 = num.intValue();
                                        wz7Var4.b = intValue2;
                                        ((rre) view3).w(wz7.a(intValue2), true);
                                        if (f02 != zz7Var3.f0()) {
                                            zz7Var3.n.j3.O(true);
                                        }
                                        sr7 sr7Var4 = zz7Var3.f;
                                        if (sr7Var4 != null) {
                                            sr7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i18 == 1) {
                        Activity parentActivity2 = zz7Var2.getParentActivity();
                        String M02 = rf6.M0(2131752699, null);
                        int i21 = wz7Var2.b;
                        int i22 = wz7Var2.a + 1;
                        if (wz7Var3 != null) {
                            i13 = wz7Var3.a - 1;
                        }
                        sk.U(parentActivity2, M02, i21, i22, i13, new yjf() { // from class: yz7
                            @Override // yjf
                            public final void a(Object obj4) {
                                byte b3 = b2;
                                wz7 wz7Var4 = wz7Var2;
                                View view3 = view2;
                                zz7 zz7Var3 = zz7Var2;
                                Integer num = (Integer) obj4;
                                switch (b3) {
                                    case 0:
                                        boolean f0 = zz7Var3.f0();
                                        int intValue = num.intValue();
                                        wz7Var4.a = intValue;
                                        ((rre) view3).w(wz7.a(intValue), true);
                                        if (f0 != zz7Var3.f0()) {
                                            zz7Var3.n.j3.O(true);
                                        }
                                        sr7 sr7Var3 = zz7Var3.f;
                                        if (sr7Var3 != null) {
                                            sr7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean f02 = zz7Var3.f0();
                                        int intValue2 = num.intValue();
                                        wz7Var4.b = intValue2;
                                        ((rre) view3).w(wz7.a(intValue2), true);
                                        if (f02 != zz7Var3.f0()) {
                                            zz7Var3.n.j3.O(true);
                                        }
                                        sr7 sr7Var4 = zz7Var3.f;
                                        if (sr7Var4 != null) {
                                            sr7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i18 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new wz7(0, 1439));
                        }
                        zz7Var2.n.j3.O(true);
                        sr7 sr7Var3 = zz7Var2.f;
                        if (sr7Var3 != null) {
                            sr7Var3.run();
                            break;
                        }
                    }
                }
                break;
            case 10:
                ((PasskeysActivity) obj3).k0((aff) obj, (View) obj2);
                break;
            default:
                uo8 uo8Var = (uo8) obj3;
                Object obj4 = ((aff) obj).H;
                if (obj4 instanceof z77) {
                    z77 z77Var = (z77) obj4;
                    Bundle bundle2 = new Bundle();
                    long E0 = z77.E0(z77Var.k);
                    fac facVar = z77Var.k;
                    if (E0 >= 0) {
                        bundle2.putLong("user_id", z77.E0(facVar));
                    } else {
                        bundle2.putLong("chat_id", -z77.E0(facVar));
                    }
                    bundle2.putInt("message_id", z77Var.j1());
                    wu1 wu1Var = new wu1(bundle2);
                    e eVar = uo8Var.a;
                    jl3.J3(wu1Var, z77Var);
                    eVar.presentFragment(wu1Var);
                    break;
                }
                break;
        }
    }

    @Override // qx4
    public final Object k(Object obj) {
        return Float.valueOf(((dn4) this.b).a / 100.0f);
    }

    @Override // r26
    public final void m(Exception exc) {
        cv cvVar = (cv) this.b;
        RectF rectF = ProfileActivity.o7;
        qe4.e("mlkit: failed to detect language in selection", exc);
        cvVar.run();
    }

    @Override // sm0
    public final void n(Canvas canvas, int i) {
        ((fj8) this.b).j(canvas, i);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        bf8 bf8Var = (bf8) this.b;
        bf8Var.H0 = true;
        bf8Var.G0 = false;
    }

    @Override // yff
    public final void p() {
        sdb sdbVar = (sdb) this.b;
        TextView textView = sdbVar.U0;
        boolean a = sdbVar.h0.a();
        ImageView imageView = sdbVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        qq9 qq9Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 1:
                ov7 ov7Var = ((lv7) obj).b;
                SparseArray sparseArray = ov7Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    mv7 mv7Var = (mv7) sparseArray.valueAt(i2);
                    TLRPC.Document document = mv7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        pq9 pq9Var = ov7Var.getMediaDataController().D0;
                        TLRPC.Document document2 = mv7Var.e;
                        ArrayList arrayList2 = pq9Var.e;
                        if (document2 != null) {
                            if (!pq9Var.f) {
                                pq9Var.f(true);
                                pq9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((oq9) arrayList2.get(i3)).a == null || ((oq9) arrayList2.get(i3)).a.id != document2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (mv7Var.g != null && (qq9Var = (qq9) ov7Var.getMediaDataController().d0.get(mv7Var.g)) != null) {
                        qq9Var.c = true;
                        qq9Var.a();
                        int i4 = qq9Var.a;
                        le4 I = le4.I(i4);
                        String str = qq9Var.b;
                        I.b(str, false);
                        cw6.e0(i4).l1(str, null, true);
                    }
                    if (mv7Var == ov7Var.K) {
                        ov7Var.Q = null;
                        ov7Var.K = (mv7) ov7Var.b.get(0);
                        ov7Var.L = true;
                    }
                    ov7Var.a.remove(mv7Var);
                    ov7Var.c.remove(mv7Var);
                }
                ov7Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    zxd zxdVar = new zxd();
                    d1c d1cVar = new d1c(b2);
                    zxdVar.id = d1cVar;
                    d1cVar.id = document3.id;
                    d1cVar.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    d1cVar.file_reference = bArr;
                    if (bArr == null) {
                        d1cVar.file_reference = new byte[0];
                    }
                    zxdVar.unsave = true;
                    ov7Var.getConnectionsManager().sendRequest(zxdVar, new mf1((byte) 2));
                }
                ov7Var.k0();
                ov7Var.p0();
                ov7Var.e.f();
                bfVar.dismiss();
                break;
            case 7:
                ((a38) obj).a.Z1.p();
                break;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                oia.q = "";
                oia.v = false;
                oia.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof pte) {
                            bwe.X(((pte) childAt).getTextView(), ave.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ws7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 16:
                PhotoViewer photoViewer = (PhotoViewer) ((t41) obj).c;
                try {
                    pm.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 19:
                ((fn8) obj).finishFragment();
                break;
            case 20:
                ((an8) obj).a.V.p();
                break;
            case 22:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i7 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                RectF rectF = ProfileActivity.o7;
                ((hu8) obj).a(1);
                break;
        }
    }

    @Override // v86
    public final void a() {
    }

    @Override // v86
    public final void l() {
    }

    @Override // v86
    public final void s() {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
