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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o9 extends FrameLayout implements f05, zxb {
    public final int a;
    public final jo b;
    public final jo c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout k = zu2.k(activity, 1);
        jo joVar = new jo(activity, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setTranslationY(-bm.M(1.0f));
        k.addView(joVar, l3f.o(-1, 18));
        jo joVar2 = new jo(activity, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(13.0f));
        k.addView(joVar2, l3f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(k, l3f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable K0 = gyb.K0(false);
        ezb M = izb.M(gyb.c6);
        setBackground(K0);
        izb.j(this, K0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override // f05
    public final void c(ArrayList arrayList) {
        jo joVar;
        String str;
        String str2;
        String a0;
        String a02;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            d05 d05Var = (d05) this.e.get(0);
            d05Var.getClass();
            if (d05Var.g(ConnectionsManager.getInstance(ilc.t0).getCurrentTime())) {
                n9Var.a(d05Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d05Var.f;
                n9Var.a(tL_starGiftAuctionState != null ? Math.max(0, tL_starGiftAuctionState.next_round_at) : 0);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(ki6.M0(2131750287, null), true, true);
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
            joVar = this.b;
            if (i >= size2) {
                break;
            }
            d05 d05Var2 = (d05) this.e.get(i);
            boolean g = d05Var2.g(currentTime);
            int i2 = size2;
            long j = d05Var2.c;
            z |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new bn(j, joVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = d05Var2.d();
            z2 |= d == 2 || d == 3;
            i++;
            size2 = i2;
        }
        int i3 = size2;
        spannableStringBuilder.append(' ');
        if (z) {
            if (i3 == 1) {
                str = null;
                a02 = ki6.M0(2131750352, null);
            } else {
                str = null;
                a02 = ki6.a0(null, null, 2131750351, Integer.valueOf(i3));
            }
            spannableStringBuilder.append((CharSequence) a02);
        } else {
            str = null;
            spannableStringBuilder.append((CharSequence) (i3 == 1 ? ki6.M0(2131750370, null) : ki6.a0(null, null, 2131750369, Integer.valueOf(i3))));
        }
        joVar.c(spannableStringBuilder, true, true);
        this.f = false;
        jo joVar2 = this.c;
        if (z) {
            joVar2.setText(ki6.M0(2131750364, str));
        } else if (z2) {
            joVar2.setText(ki6.M0(2131750363, str));
            this.f = true;
        } else if (i3 > 1) {
            joVar2.setText(ki6.M0(2131750359, str));
        } else {
            int i4 = ((d05) this.e.get(0)).i;
            if (i4 == 1) {
                a0 = ki6.M0(2131750362, str);
            } else if (i4 == 2) {
                a0 = ki6.M0(2131750361, str);
            } else if (i4 == 3) {
                a0 = ki6.M0(2131750360, str);
            } else {
                int i5 = i4 % 100;
                if (i5 < 11 || i5 > 13) {
                    int i6 = i4 % 10;
                    if (i6 == 1) {
                        str2 = null;
                        a0 = ki6.a0(null, null, 2131750354, Integer.valueOf(i4));
                    } else if (i6 == 2) {
                        str2 = null;
                        a0 = ki6.a0(null, null, 2131750357, Integer.valueOf(i4));
                    } else if (i6 != 3) {
                        str2 = null;
                        a0 = ki6.a0(null, null, 2131750353, Integer.valueOf(i4));
                    } else {
                        str2 = null;
                        a0 = ki6.a0(null, null, 2131750355, Integer.valueOf(i4));
                    }
                } else {
                    str2 = null;
                    a0 = ki6.a0(null, null, 2131750353, Integer.valueOf(i4));
                }
                joVar2.setText(ki6.a0(str2, str2, 2131750358, a0));
            }
            str2 = str;
            joVar2.setText(ki6.a0(str2, str2, 2131750358, a0));
        }
        updateColors();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        h05.c(i).f.add(this);
        c(h05.c(i).c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h05.c(this.a).f.remove(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    @Override // zxb
    public final void updateColors() {
        this.b.setTextColor(gyb.v0(null, gyb.A6, false));
        this.c.setTextColor(gyb.v0(null, this.f ? gyb.k7 : gyb.s6, false));
        invalidate();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
