// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class uqb extends FrameLayout implements gs4 {
    public final tqb a;
    public final FrameLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public float n;
    public float r;
    public int s;
    public ValueAnimator w;
    public yvc x;
    public yvc y;

    public uqb(Activity activity) {
        super(activity);
        tqb tqbVar = new tqb(this, activity);
        this.a = tqbVar;
        final byte b = 0;
        tqbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131744152, null));
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout, zdf.s(-2, -1, v18.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: sqb
            public final /* synthetic */ uqb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                uqb uqbVar = this.b;
                switch (b3) {
                    case 0:
                        uqbVar.b(-1);
                        break;
                    case 1:
                        uqbVar.b(0);
                        break;
                    default:
                        uqbVar.b(1);
                        break;
                }
            }
        });
        nkf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setTextColor(-1);
        textView2.setText(on6.M0(2131744106, null));
        frameLayout2.addView(textView2, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout2, zdf.s(-2, -1, v18.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: sqb
            public final /* synthetic */ uqb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                uqb uqbVar = this.b;
                switch (b3) {
                    case 0:
                        uqbVar.b(-1);
                        break;
                    case 1:
                        uqbVar.b(0);
                        break;
                    default:
                        uqbVar.b(1);
                        break;
                }
            }
        });
        nkf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setTextColor(-1);
        textView3.setText(on6.M0(2131743971, null));
        frameLayout3.addView(textView3, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout3, zdf.t(-2, -1, v18.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: sqb
            public final /* synthetic */ uqb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                uqb uqbVar = this.b;
                switch (b32) {
                    case 0:
                        uqbVar.b(-1);
                        break;
                    case 1:
                        uqbVar.b(0);
                        break;
                    default:
                        uqbVar.b(1);
                        break;
                }
            }
        });
        nkf.a(frameLayout3);
        addView(tqbVar, zdf.e(-2, -1, v18.x1));
    }

    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, i);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 29));
        this.w.setDuration(320L);
        this.w.setInterpolator(i83.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            yvc yvcVar = this.x;
            if (yvcVar != null) {
                yvcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((osb) this).H.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, gs4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // gs4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(lq2.f(f, -1, -16777216));
        this.e.setTextColor(lq2.f(f, -1, -16777216));
        this.h.setTextColor(lq2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(yvc yvcVar) {
        this.x = yvcVar;
    }

    public void setOnSwitchingModeListener(yvc yvcVar) {
        this.y = yvcVar;
    }
}
