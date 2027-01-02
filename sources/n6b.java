// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class n6b extends FrameLayout implements cl4 {
    public final m6b a;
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
    public xjf x;
    public xjf y;

    public n6b(Activity activity) {
        super(activity);
        m6b m6bVar = new m6b(this, activity);
        this.a = m6bVar;
        final byte b = 0;
        m6bVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        final byte b2 = 1;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setTextColor(-1);
        textView.setText(md6.M0(2131744010, null));
        frameLayout.addView(textView, f2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        m6bVar.addView(frameLayout, f2i.s(-2, -1, jq7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: l6b
            public final /* synthetic */ n6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                n6b n6bVar = this.b;
                switch (b3) {
                    case 0:
                        n6bVar.b(-1);
                        break;
                    case 1:
                        n6bVar.b(0);
                        break;
                    default:
                        n6bVar.b(1);
                        break;
                }
            }
        });
        bai.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setTextColor(-1);
        textView2.setText(md6.M0(2131743946, null));
        frameLayout2.addView(textView2, f2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        m6bVar.addView(frameLayout2, f2i.s(-2, -1, jq7.w1, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: l6b
            public final /* synthetic */ n6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                n6b n6bVar = this.b;
                switch (b3) {
                    case 0:
                        n6bVar.b(-1);
                        break;
                    case 1:
                        n6bVar.b(0);
                        break;
                    default:
                        n6bVar.b(1);
                        break;
                }
            }
        });
        bai.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setTextColor(-1);
        textView3.setText(md6.M0(2131743802, null));
        frameLayout3.addView(textView3, f2i.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        m6bVar.addView(frameLayout3, f2i.t(-2, -1, jq7.w1, 0, 0, 0, 0));
        final byte b3 = 2;
        frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: l6b
            public final /* synthetic */ n6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                n6b n6bVar = this.b;
                switch (b32) {
                    case 0:
                        n6bVar.b(-1);
                        break;
                    case 1:
                        n6bVar.b(0);
                        break;
                    default:
                        n6bVar.b(1);
                        break;
                }
            }
        });
        bai.a(frameLayout3);
        addView(m6bVar, f2i.e(-2, -1, jq7.x1));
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
        ofFloat.addUpdateListener(new w5b(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(q33.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            xjf xjfVar = this.x;
            if (xjfVar != null) {
                xjfVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((c8b) this).H.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View, cl4
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // cl4
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(im2.f(f, -1, -16777216));
        this.e.setTextColor(im2.f(f, -1, -16777216));
        this.h.setTextColor(im2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(xjf xjfVar) {
        this.x = xjfVar;
    }

    public void setOnSwitchingModeListener(xjf xjfVar) {
        this.y = xjfVar;
    }
}
