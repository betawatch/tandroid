// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mr implements sr, DialogInterface.OnClickListener {
    public cf a;
    public nr b;
    public CharSequence c;
    public final /* synthetic */ tr d;

    public mr(tr trVar) {
        this.d = trVar;
    }

    @Override // sr
    public final boolean a() {
        cf cfVar = this.a;
        if (cfVar != null) {
            return cfVar.isShowing();
        }
        return false;
    }

    @Override // sr
    public final int b() {
        return 0;
    }

    @Override // sr
    public final void c(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // sr
    public final CharSequence d() {
        return this.c;
    }

    @Override // sr
    public final void dismiss() {
        cf cfVar = this.a;
        if (cfVar != null) {
            cfVar.dismiss();
            this.a = null;
        }
    }

    @Override // sr
    public final Drawable f() {
        return null;
    }

    @Override // sr
    public final void g(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // sr
    public final void i(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // sr
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // sr
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // sr
    public final void m(int i, int i2) {
        if (this.b == null) {
            return;
        }
        tr trVar = this.d;
        pe peVar = new pe(trVar.getPopupContext());
        ae aeVar = (ae) peVar.c;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            aeVar.f = charSequence;
        }
        nr nrVar = this.b;
        int selectedItemPosition = trVar.getSelectedItemPosition();
        aeVar.l = nrVar;
        aeVar.m = this;
        aeVar.a = selectedItemPosition;
        aeVar.b = true;
        cf E = peVar.E();
        this.a = E;
        AlertController$RecycleListView alertController$RecycleListView = E.f.e;
        kr.d(alertController$RecycleListView, i);
        kr.c(alertController$RecycleListView, i2);
        this.a.show();
    }

    @Override // sr
    public final int n() {
        return 0;
    }

    @Override // sr
    public final void o(ListAdapter listAdapter) {
        this.b = (nr) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        tr trVar = this.d;
        trVar.setSelection(i);
        if (trVar.getOnItemClickListener() != null) {
            trVar.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
