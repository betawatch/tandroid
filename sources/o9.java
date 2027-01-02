// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements vw4, xue {
    public final int a;
    public final xo b;
    public final xo c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout n = vd4.n(activity, 1);
        xo xoVar = new xo(activity, false, false, false);
        this.b = xoVar;
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        xoVar.setTranslationY(-pm.M(1.0f));
        n.addView(xoVar, f2i.o(-1, 18));
        xo xoVar2 = new xo(activity, false, false, false);
        this.c = xoVar2;
        xoVar2.setTextSize(pm.M(13.0f));
        n.addView(xoVar2, f2i.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(n, f2i.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = eve.L0(false);
        bwe M = fwe.M(eve.c6);
        setBackground(L0);
        fwe.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override // vw4
    public final void c(ArrayList arrayList) {
        xo xoVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            tw4 tw4Var = (tw4) this.e.get(0);
            tw4Var.getClass();
            if (tw4Var.g(ConnectionsManager.getInstance(yhf.w0).getCurrentTime())) {
                n9Var.a(tw4Var.d.auction_start_date);
            } else {
                cxc cxcVar = tw4Var.f;
                n9Var.a(cxcVar != null ? Math.max(0, cxcVar.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(md6.M0(2131750216, null), true, true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size2 = this.e.size();
        if (size2 == 0) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            xoVar = this.b;
            if (i >= size2) {
                break;
            }
            tw4 tw4Var2 = (tw4) this.e.get(i);
            boolean g = tw4Var2.g(currentTime);
            int i2 = size2;
            long j = tw4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new pn(j, xoVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = tw4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = md6.M0(2131750281, null);
            } else {
                str = null;
                a02 = md6.a0(null, null, 2131750280, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? md6.M0(2131750299, null) : md6.a0(null, null, 2131750298, Integer.valueOf(i3))));
        }
        xoVar.c(spannableStringBuilder, true, true);
        this.f = false;
        xo xoVar2 = this.c;
        if (z) {
            xoVar2.setText(md6.M0(2131750293, str));
        } else if (z2) {
            xoVar2.setText(md6.M0(2131750292, str));
            this.f = true;
        } else if (i3 > 1) {
            xoVar2.setText(md6.M0(2131750288, str));
        } else {
            int i4 = ((tw4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = md6.M0(2131750291, str);
            } else if (i4 == 2) {
                a0 = md6.M0(2131750290, str);
            } else if (i4 == 3) {
                a0 = md6.M0(2131750289, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = md6.a0(null, null, 2131750283, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = md6.a0(null, null, 2131750286, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = md6.a0(null, null, 2131750282, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = md6.a0(null, null, 2131750284, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = md6.a0(null, null, 2131750282, Integer.valueOf(i4));
                }
                xoVar2.setText(md6.a0(str2, str2, 2131750287, a0));
            }
            str2 = str;
            xoVar2.setText(md6.a0(str2, str2, 2131750287, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        xw4.c(i).f.add(this);
        c(xw4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        this.b.setTextColor(eve.v0(null, eve.A6, false));
        this.c.setTextColor(eve.v0(null, this.f ? eve.k7 : eve.s6, false));
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
