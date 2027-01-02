// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qk2 extends FrameLayout {
    public final mx a;
    public mk2 b;
    public xjf c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public qk2(Activity activity, dl4 dl4Var) {
        super(activity);
        mx mxVar = new mx(this, activity);
        this.a = mxVar;
        mxVar.setAdapter(new ok2(this, activity, dl4Var, (byte) 0));
        mxVar.setLayoutManager(new h66(0, false));
        mxVar.setClipToPadding(false);
        mxVar.setVisibility(8);
        mxVar.setWillNotDraw(false);
        mxVar.setOnItemClickListener(new t(this, (byte) 15));
        addView(mxVar, f2i.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        mx mxVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            mxVar.invalidate();
            mxVar.setVisibility(z ? 0 : 8);
            return;
        }
        mxVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new ds1(this, (byte) 17));
        this.f.addListener(new a8((Object) this, z, (byte) 20));
        this.f.setInterpolator(q33.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(xjf xjfVar) {
        this.c = xjfVar;
    }

    public void setSelected(mk2 mk2Var) {
        this.b = mk2Var;
        pm.a4(this.a);
    }
}
