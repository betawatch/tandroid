// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class na4 extends zv3 {
    public final sl f2;
    public int g2;
    public final tn h2;
    public final /* synthetic */ int i2;
    public final /* synthetic */ stb j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na4(Activity activity, stb stbVar, int i, stb stbVar2) {
        super(activity, stbVar);
        this.i2 = i;
        this.j2 = stbVar2;
        this.f2 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.h2 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(xtb.v0(this.g2 < 0 ? xtb.p7 : xtb.P5, this.j2), false);
        tn tnVar = this.h2;
        tnVar.u(a);
        tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        tnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(R.id.menu_bold) != null) {
            return;
        }
        menu.removeItem(android.R.id.shareText);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131753656, null));
        spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_bold, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pf6.M0(2131748833, null));
        spannableStringBuilder2.setSpan(new zdc(ol.o1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_italic, 7, spannableStringBuilder2);
        menu.add(R.id.menu_groupbolditalic, R.id.menu_link, 8, pf6.M0(2131751701, null));
        menu.add(R.id.menu_groupbolditalic, R.id.menu_regular, 9, pf6.M0(2131746051, null));
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.h2;
        if (tnVar != null) {
            this.g2 = this.i2 - charSequence.length();
            tnVar.a();
            tnVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
