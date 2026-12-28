// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kr implements qr, DialogInterface.OnClickListener {
    public af a;
    public lr b;
    public CharSequence c;
    public final /* synthetic */ rr d;

    public kr(rr rrVar) {
        this.d = rrVar;
    }

    @Override // qr
    public final boolean a() {
        af afVar = this.a;
        if (afVar != null) {
            return afVar.isShowing();
        }
        return false;
    }

    @Override // qr
    public final int b() {
        return 0;
    }

    @Override // qr
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // qr
    public final void dismiss() {
        af afVar = this.a;
        if (afVar != null) {
            afVar.dismiss();
            this.a = null;
        }
    }

    @Override // qr
    public final CharSequence e() {
        return this.c;
    }

    @Override // qr
    public final Drawable h() {
        return null;
    }

    @Override // qr
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // qr
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // qr
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // qr
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // qr
    public final void n(int i, int i2) {
        if (this.b == null) {
            return;
        }
        rr rrVar = this.d;
        ne neVar = new ne(rrVar.getPopupContext());
        yd ydVar = (yd) neVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            ydVar.d = charSequence;
        }
        lr lrVar = this.b;
        int selectedItemPosition = rrVar.getSelectedItemPosition();
        ydVar.i = lrVar;
        ydVar.j = this;
        ydVar.m = selectedItemPosition;
        ydVar.l = true;
        af r = neVar.r();
        this.a = r;
        AlertController$RecycleListView alertController$RecycleListView = r.f.e;
        ir.d(alertController$RecycleListView, i);
        ir.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // qr
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        rr rrVar = this.d;
        rrVar.setSelection(i);
        if (rrVar.getOnItemClickListener() != null) {
            rrVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // qr
    public final void p(ListAdapter listAdapter) {
        this.b = (lr) listAdapter;
    }
}
