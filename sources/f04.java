// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f04 extends e14 {
    public final /* synthetic */ z6c g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ i04 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(i04 i04Var, Context context, j5b j5bVar, z6c z6cVar, boolean z) {
        super(context, j5bVar, null, 4, true, null);
        this.i0 = i04Var;
        this.g0 = z6cVar;
        this.h0 = z;
    }

    @Override // e14
    public final boolean a() {
        return this.i0.r && super.a();
    }

    @Override // e14
    public final boolean b() {
        return this.i0.s;
    }

    @Override // e14
    public final int i() {
        return this.i0.a();
    }

    @Override // e14
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_spoiler, 6, uo6.M0(2131744715, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new vrc(cn.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(uo6.M0(2131743886, null));
        v5c v5cVar = new v5c();
        v5cVar.a |= 8;
        spannableStringBuilder3.setSpan(new w5c(v5cVar, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_strike, 9, spannableStringBuilder3);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 10, uo6.M0(2131745901, null));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        i04 i04Var = this.i0;
        jp jpVar = i04Var.y;
        gn gnVar = i04Var.w;
        if (gnVar != null) {
            jpVar.u(gnVar.a(d7c.u0(i04Var.x <= 0 ? d7c.j7 : d7c.J5, this.g0), false));
        }
        int min = Math.min(cn.M(48.0f), getHeight());
        boolean z = this.h0;
        float f = z ? 0.0f : -cn.M(1.0f);
        jpVar.o(getScrollX(), (getHeight() + f) - min, (getWidth() + getScrollX()) - cn.M((z ? 0 : 44) + 12), f + getHeight());
        jpVar.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.i0.y || super.verifyDrawable(drawable);
    }
}
