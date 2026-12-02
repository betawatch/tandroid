// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kq implements qq, DialogInterface.OnClickListener {
    public qd a;
    public lq b;
    public CharSequence c;
    public final /* synthetic */ rq d;

    public kq(rq rqVar) {
        this.d = rqVar;
    }

    @Override // qq
    public final boolean a() {
        qd qdVar = this.a;
        if (qdVar != null) {
            return qdVar.isShowing();
        }
        return false;
    }

    @Override // qq
    public final int b() {
        return 0;
    }

    @Override // qq
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // qq
    public final CharSequence d() {
        return this.c;
    }

    @Override // qq
    public final void dismiss() {
        qd qdVar = this.a;
        if (qdVar != null) {
            qdVar.dismiss();
            this.a = null;
        }
    }

    @Override // qq
    public final Drawable f() {
        return null;
    }

    @Override // qq
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // qq
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // qq
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // qq
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // qq
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        rq rqVar = this.d;
        ld ldVar = new ld(rqVar.getPopupContext(), (byte) 0);
        xc xcVar = (xc) ldVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            xcVar.d = charSequence;
        }
        lq lqVar = this.b;
        int selectedItemPosition = rqVar.getSelectedItemPosition();
        xcVar.i = lqVar;
        xcVar.j = this;
        xcVar.m = selectedItemPosition;
        xcVar.l = true;
        qd b0 = ldVar.b0();
        this.a = b0;
        AlertController$RecycleListView alertController$RecycleListView = b0.f.e;
        iq.d(alertController$RecycleListView, i);
        iq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // qq
    public final int n() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        rq rqVar = this.d;
        rqVar.setSelection(i);
        if (rqVar.getOnItemClickListener() != null) {
            rqVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // qq
    public final void p(ListAdapter listAdapter) {
        this.b = (lq) listAdapter;
    }
}
