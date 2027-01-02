// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v28 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new v28());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        w28 w28Var = (w28) view;
        qlc qlcVar = (qlc) zefVar.H;
        View.OnClickListener onClickListener = zefVar.E;
        ave aveVar = w28Var.d;
        FrameLayout frameLayout = w28Var.e;
        vf0 vf0Var = w28Var.f;
        w28Var.w = qlcVar.id;
        long j = qlcVar.software_emoji_id;
        if (j != 0) {
            vf0Var.setAnimatedEmojiDrawable(en.m(w28Var.c, j, null, 3));
            frameLayout.setBackground(null);
            vf0Var.setColorFilter(null);
            w28Var.a = false;
            vf0Var.setScaleX(1.0f);
            vf0Var.setScaleY(1.0f);
        } else {
            int M = pm.M(4.0f);
            int i = eve.A6;
            fwe.B(frameLayout, eve.Z(M, eve.q1(0.04f, eve.u0(i, aveVar))), fwe.K(0.04f, i), aveVar);
            w28Var.a();
            vf0Var.setImageResource(R.drawable.msg2_permissions);
            vf0Var.setScaleX(0.666f);
            vf0Var.setScaleY(0.666f);
            vf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(qlcVar.name);
        TextView textView = w28Var.h;
        if (isEmpty) {
            textView.setText(md6.M0(2131747160, null));
        } else {
            textView.setText(qlcVar.name);
        }
        int i2 = qlcVar.last_usage_date;
        TextView textView2 = w28Var.n;
        if (i2 != 0) {
            textView2.setText(md6.a0(null, null, 2131747166, md6.x(i2, false)));
        } else {
            textView2.setText(md6.a0(null, null, 2131747179, md6.x(qlcVar.date, false)));
        }
        w28Var.r.setOnClickListener(onClickListener);
        w28Var.s = z;
        w28Var.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new w28(i, aveVar, context);
    }
}
