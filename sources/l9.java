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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l9 extends FrameLayout implements by4, vsb {
    public final int a;
    public final hn b;
    public final hn c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = of4.l(activity, 1);
        hn hnVar = new hn(activity, false, false, false);
        this.b = hnVar;
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        hnVar.setTranslationY(-gl.M(1.0f));
        l.addView(hnVar, uxe.o(-1, 18));
        hn hnVar2 = new hn(activity, false, false, false);
        this.c = hnVar2;
        hnVar2.setTextSize(gl.M(13.0f));
        l.addView(hnVar2, uxe.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(l, uxe.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = ctb.L0(false);
        wtb M = aub.M(ctb.i6);
        setBackground(L0);
        aub.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // by4
    public final void c(ArrayList arrayList) {
        hn hnVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        k9 k9Var = this.d;
        if (size == 1) {
            zx4 zx4Var = (zx4) this.e.get(0);
            zx4Var.getClass();
            if (zx4Var.g(ConnectionsManager.getInstance(bgc.t0).getCurrentTime())) {
                k9Var.a(zx4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var.f;
                k9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(ve6.M0(2131750289, null), true, true);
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
            hnVar = this.b;
            if (i >= size2) {
                break;
            }
            zx4 zx4Var2 = (zx4) this.e.get(i);
            boolean g = zx4Var2.g(currentTime);
            int i2 = size2;
            long j = zx4Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new gm(j, hnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = zx4Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = ve6.M0(2131750354, null);
            } else {
                str = null;
                a02 = ve6.a0(null, null, 2131750353, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? ve6.M0(2131750372, null) : ve6.a0(null, null, 2131750371, Integer.valueOf(i3))));
        }
        hnVar.c(spannableStringBuilder, true, true);
        this.f = false;
        hn hnVar2 = this.c;
        if (z) {
            hnVar2.setText(ve6.M0(2131750366, str));
        } else if (z2) {
            hnVar2.setText(ve6.M0(2131750365, str));
            this.f = true;
        } else if (i3 > 1) {
            hnVar2.setText(ve6.M0(2131750361, str));
        } else {
            int i4 = ((zx4) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = ve6.M0(2131750364, str);
            } else if (i4 == 2) {
                a0 = ve6.M0(2131750363, str);
            } else if (i4 == 3) {
                a0 = ve6.M0(2131750362, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = ve6.a0(null, null, 2131750356, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = ve6.a0(null, null, 2131750359, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = ve6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = ve6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = ve6.a0(null, null, 2131750355, Integer.valueOf(i4));
                }
                hnVar2.setText(ve6.a0(str2, str2, 2131750360, a0));
            }
            str2 = str;
            hnVar2.setText(ve6.a0(str2, str2, 2131750360, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        dy4.c(i).f.add(this);
        c(dy4.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dy4.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        this.b.setTextColor(ctb.w0(null, ctb.G6, false));
        this.c.setTextColor(ctb.w0(null, this.f ? ctb.q7 : ctb.y6, false));
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
