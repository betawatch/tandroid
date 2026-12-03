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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements vy4, ptb {
    public final int a;
    public final un b;
    public final un c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = wt2.m(activity, 1);
        un unVar = new un(activity, false, false, false);
        this.b = unVar;
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        unVar.setTranslationY(-ol.M(1.0f));
        m.addView(unVar, tye.o(-1, 18));
        un unVar2 = new un(activity, false, false, false);
        this.c = unVar2;
        unVar2.setTextSize(ol.M(13.0f));
        m.addView(unVar2, tye.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(m, tye.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, tye.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = xtb.L0(false);
        rub M = vub.M(xtb.i6);
        setBackground(L0);
        vub.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // vy4
    public final void c(ArrayList arrayList) {
        un unVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        k9 k9Var = this.d;
        if (size == 1) {
            ty4 ty4Var = (ty4) this.e.get(0);
            ty4Var.getClass();
            if (ty4Var.g(ConnectionsManager.getInstance(ygc.t0).getCurrentTime())) {
                k9Var.a(ty4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = ty4Var.f;
                k9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(pf6.M0(2131750289, null), true, true);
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
            unVar = this.b;
            if (i >= size2) {
                break;
            }
            ty4 ty4Var2 = (ty4) this.e.get(i);
            boolean g = ty4Var2.g(currentTime);
            int i2 = size2;
            long j = ty4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new om(j, unVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = ty4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = pf6.M0(2131750354, null);
            } else {
                str = null;
                a02 = pf6.a0(null, null, 2131750353, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? pf6.M0(2131750372, null) : pf6.a0(null, null, 2131750371, Integer.valueOf(i3))));
        }
        unVar.c(spannableStringBuilder, true, true);
        this.f = false;
        un unVar2 = this.c;
        if (z) {
            unVar2.setText(pf6.M0(2131750366, str));
        } else if (z2) {
            unVar2.setText(pf6.M0(2131750365, str));
            this.f = true;
        } else if (i3 > 1) {
            unVar2.setText(pf6.M0(2131750361, str));
        } else {
            int i4 = ((ty4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = pf6.M0(2131750364, str);
            } else if (i4 == 2) {
                a0 = pf6.M0(2131750363, str);
            } else if (i4 == 3) {
                a0 = pf6.M0(2131750362, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = pf6.a0(null, null, 2131750356, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = pf6.a0(null, null, 2131750359, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = pf6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = pf6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = pf6.a0(null, null, 2131750355, Integer.valueOf(i4));
                }
                unVar2.setText(pf6.a0(str2, str2, 2131750360, a0));
            }
            str2 = str;
            unVar2.setText(pf6.a0(str2, str2, 2131750360, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        xy4.c(i).f.add(this);
        c(xy4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xy4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        this.b.setTextColor(xtb.w0(null, xtb.G6, false));
        this.c.setTextColor(xtb.w0(null, this.f ? xtb.q7 : xtb.y6, false));
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
