// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m81 extends h81 {
    public final ArrayList n;
    public final /* synthetic */ u81 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m81(u81 u81Var) {
        super(u81Var, 2);
        this.r = u81Var;
        this.n = new ArrayList();
    }

    @Override // h81, g81
    public final void F() {
        super.F();
        ArrayList arrayList = this.n;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            arrayList.add(new ks6(0, ((n81) arrayList2.get(i)).d.a.getPath(), 0, ((n81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        l81 l81Var = (l81) view;
        nka nkaVar = (nka) l81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        a81 a81Var = ((n81) arrayList.get(i)).d;
        boolean z = a81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(a81Var);
        File file = a81Var.a;
        long lastModified = file.lastModified();
        String M0 = a81Var.h == 5 ? of6.M0(2131753926, null) : file.getName();
        String s = of6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        nkaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            nkaVar.setPhoto(file.getPath());
        }
        nkaVar.getImageView().setRoundRadius(ol.M(a81Var.h == 5 ? 20.0f : 4.0f));
        l81Var.d = z2;
        l81Var.c.setText(ol.j0(a81Var.c, false, false));
        l81Var.a.a(this.r.h.j.contains(a81Var), z);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        l81 l81Var = new l81(this, viewGroup.getContext(), (byte) 0);
        l81Var.e = (byte) 2;
        l81Var.b.addView(new nka(3, null, viewGroup.getContext()));
        return new vb9(l81Var);
    }
}
