// default package

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k92 extends LinearLayout {
    public final wqb a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k92(Activity activity, View view, int i, wqb wqbVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = wqbVar;
        int L = hm.L(18.0f);
        Paint d = wqbVar != null ? wqbVar.d("paintChatActionBackground") : null;
        d = d == null ? brb.T0("paintChatActionBackground") : d;
        int i4 = brb.a;
        setBackground(new qqb(this, view, L, d));
        setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            asb.X(textView, brb.Zc, wqbVar);
            textView.setGravity(1);
            textView.setMaxWidth(hm.L(210.0f));
            arrayList.add(textView);
            addView(textView, dve.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            asb.X(textView2, brb.Zc, wqbVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(hm.L(210.0f));
            arrayList.add(textView2);
            addView(textView2, dve.r(-2, -2, 49));
        } else {
            t49 t49Var = new t49(activity);
            t49Var.setAutoRepeat(true);
            t49Var.f(R.raw.utyan_saved_messages, op7.E1, op7.E1, null);
            t49Var.d();
            addView(t49Var, dve.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751068;
        } else {
            if (i != 1) {
                textView3.setText(nd6.M0(2131752116, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(hm.o());
                textView3.setGravity(1);
                asb.X(textView3, brb.Zc, wqbVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(hm.L(260.0f));
                addView(textView3, dve.t(-2, -2, (i == 2 ? nd6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout m = ht2.m(activity, 0);
                    addView(m, dve.t(-2, -2, nd6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i5 = brb.Zc;
                    asb.s(imageView, i5, wqbVar, PorterDuff.Mode.MULTIPLY);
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
                    asb.X(textView4, i5, wqbVar);
                    this.c.add(textView4);
                    textView4.setGravity((nd6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(hm.L(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(nd6.M0(2131751069, null));
                                    } else if (i == 2) {
                                        textView4.setText(nd6.M0(2131752118, null));
                                    } else {
                                        textView4.setText(nd6.M0(2131749167, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(nd6.M0(2131751070, null));
                            } else if (i == 2) {
                                textView4.setText(nd6.M0(2131752119, null));
                            } else {
                                textView4.setText(nd6.M0(2131749168, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(nd6.M0(2131751071, null));
                        } else if (i == 2) {
                            textView4.setText(nd6.M0(2131752120, null));
                        } else {
                            textView4.setText(nd6.M0(2131749169, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(nd6.M0(2131751072, null));
                    } else if (i == 2) {
                        textView4.setText(nd6.M0(2131752121, null));
                    } else {
                        textView4.setText(nd6.M0(2131749170, null));
                    }
                    if (nd6.a0) {
                        m.addView(textView4, dve.o(-2, -2));
                        if (i == 0) {
                            m.addView(imageView, dve.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, dve.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, dve.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            m.addView(imageView, dve.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, dve.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, dve.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        m.addView(textView4, dve.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749159;
        }
        te4.u(15.0f, i2, 1, textView3, null);
        asb.X(textView3, brb.Zc, wqbVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(hm.L(260.0f));
        addView(textView3, dve.t(-2, -2, (i == 2 ? nd6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(brb.v0(brb.Zc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
