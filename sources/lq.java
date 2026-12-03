// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lq implements rq, DialogInterface.OnClickListener {
    public rd a;
    public mq b;
    public CharSequence c;
    public final /* synthetic */ sq d;

    public lq(sq sqVar) {
        this.d = sqVar;
    }

    @Override // rq
    public final boolean a() {
        rd rdVar = this.a;
        if (rdVar != null) {
            return rdVar.isShowing();
        }
        return false;
    }

    @Override // rq
    public final int b() {
        return 0;
    }

    @Override // rq
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // rq
    public final CharSequence d() {
        return this.c;
    }

    @Override // rq
    public final void dismiss() {
        rd rdVar = this.a;
        if (rdVar != null) {
            rdVar.dismiss();
            this.a = null;
        }
    }

    @Override // rq
    public final Drawable f() {
        return null;
    }

    @Override // rq
    public final void i(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // rq
    public final void j(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // rq
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // rq
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // rq
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        sq sqVar = this.d;
        md mdVar = new md(sqVar.getPopupContext(), (byte) 0);
        yc ycVar = (yc) mdVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            ycVar.d = charSequence;
        }
        mq mqVar = this.b;
        int selectedItemPosition = sqVar.getSelectedItemPosition();
        ycVar.i = mqVar;
        ycVar.j = this;
        ycVar.m = selectedItemPosition;
        ycVar.l = true;
        rd b0 = mdVar.b0();
        this.a = b0;
        AlertController$RecycleListView alertController$RecycleListView = b0.f.e;
        jq.d(alertController$RecycleListView, i);
        jq.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // rq
    public final int n() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        sq sqVar = this.d;
        sqVar.setSelection(i);
        if (sqVar.getOnItemClickListener() != null) {
            sqVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // rq
    public final void p(ListAdapter listAdapter) {
        this.b = (mq) listAdapter;
    }
}
