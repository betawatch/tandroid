// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q82 extends LinearLayout {
    public final wue a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q82(Activity activity, View view, int i, wue wueVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = wueVar;
        setBackground(ave.f0(pm.M(18.0f), this, view, wueVar));
        setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            bwe.X(textView, ave.Tc, wueVar);
            textView.setGravity(1);
            textView.setMaxWidth(pm.M(210.0f));
            arrayList.add(textView);
            addView(textView, g2i.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            bwe.X(textView2, ave.Tc, wueVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(pm.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, g2i.r(-2, -2, 49));
        } else {
            d79 d79Var = new d79(activity);
            d79Var.setAutoRepeat(true);
            d79Var.f(R.raw.utyan_saved_messages, ws7.E1, ws7.E1, null);
            d79Var.d();
            addView(d79Var, g2i.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751058;
        } else {
            if (i != 1) {
                textView3.setText(rf6.M0(2131752106, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(pm.o());
                textView3.setGravity(1);
                bwe.X(textView3, ave.Tc, wueVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(pm.M(260.0f));
                addView(textView3, g2i.t(-2, -2, (i == 2 ? rf6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout n = of4.n(activity, 0);
                    addView(n, g2i.t(-2, -2, rf6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i4 = ave.Tc;
                    bwe.s(imageView, i4, wueVar, PorterDuff.Mode.MULTIPLY);
                    if (i == 0) {
                        imageView.setImageResource(R.drawable.ic_lock_white);
                    } else if (i == 2) {
                        imageView.setImageResource(R.drawable.list_circle);
                    } else {
                        imageView.setImageResource(R.drawable.groups_overview_check);
                    }
                    this.d.add(imageView);
                    TextView textView4 = new TextView(activity);
                    textView4.setTextSize(1, 15.0f);
                    bwe.X(textView4, i4, wueVar);
                    this.c.add(textView4);
                    textView4.setGravity((rf6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(pm.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(rf6.M0(2131751059, null));
                                    } else if (i == 2) {
                                        textView4.setText(rf6.M0(2131752108, null));
                                    } else {
                                        textView4.setText(rf6.M0(2131749087, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(rf6.M0(2131751060, null));
                            } else if (i == 2) {
                                textView4.setText(rf6.M0(2131752109, null));
                            } else {
                                textView4.setText(rf6.M0(2131749088, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(rf6.M0(2131751061, null));
                        } else if (i == 2) {
                            textView4.setText(rf6.M0(2131752110, null));
                        } else {
                            textView4.setText(rf6.M0(2131749089, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(rf6.M0(2131751062, null));
                    } else if (i == 2) {
                        textView4.setText(rf6.M0(2131752111, null));
                    } else {
                        textView4.setText(rf6.M0(2131749090, null));
                    }
                    if (rf6.a0) {
                        n.addView(textView4, g2i.o(-2, -2));
                        if (i == 0) {
                            n.addView(imageView, g2i.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            n.addView(imageView, g2i.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            n.addView(imageView, g2i.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            n.addView(imageView, g2i.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            n.addView(imageView, g2i.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            n.addView(imageView, g2i.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        n.addView(textView4, g2i.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749079;
        }
        of4.v(15.0f, i2, 1, textView3, null);
        bwe.X(textView3, ave.Tc, wueVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(pm.M(260.0f));
        addView(textView3, g2i.t(-2, -2, (i == 2 ? rf6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
        i3 = 0;
        while (i3 < 4) {
        }
    }

    public void setStatusText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((TextView) arrayList.get(i3)).setTextColor(i);
            i3++;
        }
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(ave.u0(ave.Tc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
