// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class n8e extends d01 {
    public final int k1;
    public final GradientDrawable l1;
    public final b9e m1;
    public int n1;

    public n8e(Context context, e eVar, b9e b9eVar, bqd bqdVar) {
        super(1, bqdVar, context, true);
        this.k1 = an.M(12.0f);
        this.l1 = new GradientDrawable();
        m8e m8eVar = new m8e(this, context);
        m8eVar.addView(b9eVar, hyg.c(-1.0f, -1));
        this.b = m8eVar;
        this.m1 = b9eVar;
        b9eVar.setParentFragment(eVar);
        b9eVar.setOnScrollListener(new k8e(this));
    }

    @Override // d01
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        b9e b9eVar = this.m1;
        Objects.requireNonNull(b9eVar);
        k30 k30Var = new k30(b9eVar, (byte) 24);
        q8e q8eVar = b9eVar.h;
        arrayList.add(new jrd(q8eVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.I5));
        arrayList.add(new jrd(q8eVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.K5));
        a9e a9eVar = b9eVar.s;
        r8e r8eVar = b9eVar.n;
        a9eVar.getClass();
        og4.a(arrayList, k30Var);
        arrayList.add(new jrd(r8eVar, 4, new Class[]{lg4.class}, new String[]{"delButton"}, (Drawable[]) null, (ird) null, fqd.Ai));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.wi));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.zi));
        jnb jnbVar = b9eVar.w;
        jnbVar.getClass();
        og4.a(arrayList, k30Var);
        int i = fqd.Ff;
        arrayList.add(new jrd(r8eVar, 4, new Class[]{emb.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(r8eVar, 4, new Class[]{emb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(r8eVar, 8, new Class[]{emb.class}, new String[]{"buttonView"}, (Drawable[]) null, (ird) null, fqd.Hf));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, fqd.Gf));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i));
        ImageView imageView = jnbVar.P;
        int i2 = fqd.xf;
        arrayList.add(new jrd(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(jnbVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(b9eVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.P5));
        arrayList.add(new jrd(b9eVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        return arrayList;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public void dismiss() {
        super.dismiss();
        b9e b9eVar = this.m1;
        q28 f = q28.f(b9eVar.a);
        f.n(b9eVar, q28.z0);
        f.n(b9eVar, q28.B0);
        q28.e().k(q28.m1, 2);
    }

    @Override // d01
    public final void o0(boolean z) {
        this.s0 = true;
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.e().k(q28.l1, 2);
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.rj));
        hashSet.add(Integer.valueOf(fqd.b5));
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
