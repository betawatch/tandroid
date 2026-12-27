// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb1 implements cge, dge, v68 {
    public final /* synthetic */ fc1 a;

    public /* synthetic */ sb1(fc1 fc1Var) {
        this.a = fc1Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        return this.a.onInsetsInternal(view, h8fVar);
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = zaeVar.H;
        if (obj instanceof cc1) {
            this.a.i0(((cc1) obj).c, (bc1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.r0((zae) obj, (View) obj2);
    }
}
