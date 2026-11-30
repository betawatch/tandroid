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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n82 extends LinearLayout {
    public final kqb a;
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
    public n82(Activity activity, View view, int i, kqb kqbVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = kqbVar;
        int M = gl.M(18.0f);
        Paint d = kqbVar != null ? kqbVar.d("paintChatActionBackground") : null;
        d = d == null ? pqb.T0("paintChatActionBackground") : d;
        int i4 = pqb.a;
        setBackground(new uw9(this, view, M, d));
        setPadding(gl.M(16.0f), gl.M(12.0f), gl.M(16.0f), gl.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            nrb.X(textView, pqb.Zc, kqbVar);
            textView.setGravity(1);
            textView.setMaxWidth(gl.M(210.0f));
            arrayList.add(textView);
            addView(textView, que.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            nrb.X(textView2, pqb.Zc, kqbVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(gl.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, que.r(-2, -2, 49));
        } else {
            m49 m49Var = new m49(activity);
            m49Var.setAutoRepeat(true);
            m49Var.f(R.raw.utyan_saved_messages, ep7.E1, ep7.E1, null);
            m49Var.d();
            addView(m49Var, que.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751092;
        } else {
            if (i != 1) {
                textView3.setText(sc6.M0(2131752140, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(gl.o());
                textView3.setGravity(1);
                nrb.X(textView3, pqb.Zc, kqbVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(gl.M(260.0f));
                addView(textView3, que.t(-2, -2, (i == 2 ? sc6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout m = ks2.m(activity, 0);
                    addView(m, que.t(-2, -2, sc6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i5 = pqb.Zc;
                    nrb.s(imageView, i5, kqbVar, PorterDuff.Mode.MULTIPLY);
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
                    nrb.X(textView4, i5, kqbVar);
                    this.c.add(textView4);
                    textView4.setGravity((sc6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(gl.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(sc6.M0(2131751093, null));
                                    } else if (i == 2) {
                                        textView4.setText(sc6.M0(2131752142, null));
                                    } else {
                                        textView4.setText(sc6.M0(2131749191, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(sc6.M0(2131751094, null));
                            } else if (i == 2) {
                                textView4.setText(sc6.M0(2131752143, null));
                            } else {
                                textView4.setText(sc6.M0(2131749192, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(sc6.M0(2131751095, null));
                        } else if (i == 2) {
                            textView4.setText(sc6.M0(2131752144, null));
                        } else {
                            textView4.setText(sc6.M0(2131749193, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(sc6.M0(2131751096, null));
                    } else if (i == 2) {
                        textView4.setText(sc6.M0(2131752145, null));
                    } else {
                        textView4.setText(sc6.M0(2131749194, null));
                    }
                    if (sc6.a0) {
                        m.addView(textView4, que.o(-2, -2));
                        if (i == 0) {
                            m.addView(imageView, que.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, que.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, que.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            m.addView(imageView, que.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, que.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, que.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        m.addView(textView4, que.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749183;
        }
        me4.u(15.0f, i2, 1, textView3, null);
        nrb.X(textView3, pqb.Zc, kqbVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(gl.M(260.0f));
        addView(textView3, que.t(-2, -2, (i == 2 ? sc6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.Zc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
