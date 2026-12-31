// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class c2g extends e {
    public byte a;
    public qzf b;
    public LinearLayout c;
    public k61 d;
    public ImageView e;
    public ScrollView f;
    public aa6 h;
    public int n;
    public boolean r;
    public byte[] s;
    public final ArrayList w;

    public c2g() {
        super(null);
        this.a = (byte) 12;
        this.w = new ArrayList();
    }

    public static SpannableStringBuilder f0(String str) {
        if (str == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (i3 > 0 && i3 % 4 == 0) {
                int i4 = i3 % 24;
                spannableStringBuilder.append(i4 == 0 ? '\n' : ' ');
                if (i4 == 0) {
                    i2++;
                }
                i = spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i3));
            if (i3 % 4 == 3) {
                int i5 = i2 + 1;
                if (i2 % 2 == 1) {
                    am amVar = new am(false);
                    amVar.b = ws7.U2;
                    spannableStringBuilder.setSpan(amVar, i, spannableStringBuilder.length(), 33);
                }
                i = spannableStringBuilder.length();
                i2 = i5;
            }
        }
        return spannableStringBuilder;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        cqa cqaVar = new cqa(context, null);
        this.fragmentView = cqaVar;
        bwe.h(ave.X5, this.resourceProvider, cqaVar);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        scrollView.setPadding(0, pm.M(96.0f), 0, 0);
        this.f = scrollView;
        scrollView.addOnLayoutChangeListener(new ml1(this, (byte) 15));
        ((FrameLayout) this.fragmentView).addView(scrollView, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        scrollView.addView(linearLayout, g2i.o(-1, -2));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.e;
        int i = ave.A6;
        bwe.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.e.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.e;
        int i2 = ave.c6;
        bwe.R(imageView3, ave.d0(ave.u0(i2, this.resourceProvider), 3, -1), null, bwe.M(i2), this.resourceProvider);
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: z1g
            public final /* synthetic */ c2g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                c2g c2gVar = this.b;
                switch (b3) {
                    case 0:
                        c2gVar.finishFragment();
                        break;
                    default:
                        c2gVar.j0();
                        break;
                }
            }
        });
        ((FrameLayout) this.fragmentView).addView(this.e, g2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setAspectFit(true);
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "📝", "100_100");
        wf0Var.getImageReceiver().M(1);
        linearLayout.addView(wf0Var, g2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        bwe.X(textView, i, this.resourceProvider);
        textView.setText(rf6.M0(this.s != null ? 2131742409 : 2131742500, null));
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 32, 0, 32, 10));
        aa6 aa6Var = new aa6(context, null);
        this.h = aa6Var;
        aa6Var.setTextSize(1, 14.0f);
        this.h.setGravity(1);
        bwe.X(this.h, ave.t6, this.resourceProvider);
        bwe.G(this.h, ave.Rc, this.resourceProvider);
        byte[] bArr = this.s;
        aa6 aa6Var2 = this.h;
        if (bArr != null) {
            aa6Var2.setText(pm.S2(rf6.M0(2131742531, null), -1, 0, new a2g(this, b), null));
        } else {
            aa6Var2.setText(rf6.V(null, null, 2131742496, 12));
        }
        linearLayout.addView(this.h, g2i.t(-1, -2, 1, 32, 0, 32, 8));
        qzf qzfVar = new qzf(context, new CharSequence[]{rf6.G(12, "WalletPhraseWords", new Object[0]), rf6.G(24, "WalletPhraseWords", new Object[0])}, new qwf(this, (byte) 2), this.resourceProvider);
        this.b = qzfVar;
        qzfVar.e = true;
        qzfVar.updateColors();
        this.b.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        this.b.setClipToPadding(false);
        linearLayout.addView(this.b, g2i.t(-1, -2, 1, 0, 0, 0, 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.c = linearLayout2;
        linearLayout2.setOrientation(1);
        this.c.setGravity(1);
        this.c.setClipChildren(false);
        linearLayout.addView(this.c, g2i.t(-1, -2, 1, 0, 16, 0, 0));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.d = k61Var;
        k61Var.f();
        this.d.setText(rf6.M0(2131742499, null));
        this.d.setEnabled(false);
        this.d.setOnClickListener(new View.OnClickListener(this) { // from class: z1g
            public final /* synthetic */ c2g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                c2g c2gVar = this.b;
                switch (b3) {
                    case 0:
                        c2gVar.finishFragment();
                        break;
                    default:
                        c2gVar.j0();
                        break;
                }
            }
        });
        linearLayout.addView(this.d, g2i.t(-1, 48, 1, 0, 24, 0, 0));
        e0(context);
        k0();
        return this.fragmentView;
    }

    public final void e0(Context context) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((d4g) obj).getWord());
        }
        this.c.removeAllViews();
        arrayList2.clear();
        int i2 = 0;
        while (i2 < this.a) {
            byte b = 1;
            d4g d4gVar = new d4g(i2, this.resourceProvider, context, i2 == 0);
            d4gVar.setOnTextChangedListener(new a2g(this, b));
            byte b2 = 9;
            d4gVar.setOnPasteListener(new y9f(this, i2, b2));
            d4gVar.setOnNextListener(new i0f(this, i2, d4gVar, b2));
            this.c.addView(d4gVar, g2i.t(-1, 50, 1, 0, i2 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(d4gVar);
            i2++;
        }
        for (int i3 = 0; i3 < arrayList.size() && i3 < arrayList2.size(); i3++) {
            if (!((String) arrayList.get(i3)).isEmpty()) {
                ((d4g) arrayList2.get(i3)).setText((String) arrayList.get(i3));
            }
        }
    }

    public final void i0(String str, c cVar, e eVar, String str2) {
        this.d.setLoading(false);
        if ("WRONG_CONTRACT".equalsIgnoreCase(str2) || "INVALID_PHRASE".equalsIgnoreCase(str2)) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = rf6.M0(2131742488, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131742487, null);
            c50.v(null, 2131742468, alertDialog$Builder, null);
            return;
        }
        if (str2 != null) {
            j41.b0(this).g0(str2, false);
            return;
        }
        if (this.r && !TextUtils.isEmpty(str) && !TextUtils.equals(str, cVar.A())) {
            new l85(this.currentAccount, getParentActivity(), str).C();
        }
        pm.i3(new psf(this, eVar, (byte) 25), 300L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Finally extract failed */
    public final void j0() {
        byte[] bArr;
        String str;
        FrameLayout frameLayout;
        if (this.d.U) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((d4g) obj).getWord().toLowerCase().trim());
        }
        int max = Math.max(0, arrayList.size() - 1);
        ArrayList arrayList3 = new ArrayList();
        try {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add(((String) obj2).getBytes(StandardCharsets.UTF_8));
                long length = max + r8.length;
                max = (int) length;
                if (length != max) {
                    throw new ArithmeticException();
                }
            }
            byte[] bArr2 = new byte[max];
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                try {
                    if (i4 > 0) {
                        bArr2[i3] = 32;
                        i3++;
                    }
                    byte[] bArr3 = (byte[]) arrayList3.get(i4);
                    System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
                    i3 += bArr3.length;
                } finally {
                    Arrays.fill(bArr2, (byte) 0);
                }
            }
            v75 v75Var = new v75(bArr2);
            try {
                this.d.setLoading(true);
                if (this.s != null) {
                    try {
                        bArr = WalletEngine2.secretPhraseToPublicKey(v75Var);
                    } catch (Exception e) {
                        qe4.g(e, true);
                        bArr = null;
                    }
                    if (bArr == null) {
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = rf6.M0(2131742488, null);
                        bfVar.X = rf6.M0(2131742487, null);
                        alertDialog$Builder.j(rf6.M0(2131742468, null), null);
                        alertDialog$Builder.o();
                    } else if (Arrays.equals(bArr, this.s)) {
                        c F = c.F(this.currentAccount);
                        F.c.q(zhf.h(this.currentAccount).e(), bArr, v75Var, new b2g(this, F, (byte) 0));
                    } else {
                        try {
                            str = WalletEngine2.secretPhraseToAddress(v75Var);
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            frameLayout = null;
                        } else {
                            frameLayout = new FrameLayout(getParentActivity());
                            TextView textView = new TextView(getParentActivity());
                            textView.setTextSize(1, 14.0f);
                            bwe.X(textView, ave.A6, this.resourceProvider);
                            textView.setText(f0(str));
                            textView.setPadding(pm.M(10.0f), pm.M(12.0f), pm.M(10.0f), pm.M(12.0f));
                            textView.setTypeface(pm.r1("fonts/rmono.ttf"));
                            int M = pm.M(10.0f);
                            int i5 = ave.U6;
                            ShapeDrawable Z = ave.Z(M, ave.u0(i5, this.resourceProvider));
                            xve M2 = bwe.M(i5);
                            wue wueVar = this.resourceProvider;
                            textView.setBackground(Z);
                            bwe.j(textView, Z, M2, null, wueVar);
                            textView.setGravity(17);
                            frameLayout.addView(textView, g2i.d(-1, -2.0f, 7, 16.0f, 0.0f, 16.0f, 0.0f));
                        }
                        this.d.setLoading(false);
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = rf6.M0(2131742266, null);
                        bfVar2.X = rf6.M0(2131742265, null);
                        alertDialog$Builder2.n(frameLayout);
                        alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                    }
                } else {
                    this.d.setLoading(true);
                    c F2 = c.F(this.currentAccount);
                    e eVar = null;
                    String A = F2.A();
                    if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                        eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                    }
                    F2.M(false, true, v75Var, new qv0((Object) this, A, (Object) F2, (Object) eVar, (byte) 25));
                }
                v75Var.close();
            } catch (Throwable th) {
                try {
                    v75Var.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } finally {
            int size3 = arrayList3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                Arrays.fill((byte[]) obj3, (byte) 0);
            }
        }
    }

    public final void k0() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            if (((d4g) obj).getWord().isEmpty()) {
                break;
            }
        }
        this.d.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams;
        ScrollView scrollView = this.f;
        if (scrollView != null) {
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            int max = Math.max(i4, this.n);
            if (layoutParams2.bottomMargin != max) {
                layoutParams2.bottomMargin = max;
                this.f.setLayoutParams(layoutParams2);
            }
        }
        ImageView imageView = this.e;
        if (imageView == null || (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.topMargin = pm.M(12.0f) + i2;
        this.e.setLayoutParams(layoutParams);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final qbg onInsetsInternal(View view, qbg qbgVar) {
        this.n = qbgVar.a.f(8).d;
        return super.onInsetsInternal(view, qbgVar);
    }
}
