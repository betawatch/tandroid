// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s81 extends n81 {
    public final ArrayList n;
    public final /* synthetic */ a91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(a91 a91Var) {
        super(a91Var, 2);
        this.r = a91Var;
        this.n = new ArrayList();
    }

    @Override // n81, m81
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
            arrayList.add(new ct6(0, ((t81) arrayList2.get(i)).d.a.getPath(), 0, ((t81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        r81 r81Var = (r81) view;
        hma hmaVar = (hma) r81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        g81 g81Var = ((t81) arrayList.get(i)).d;
        boolean z = g81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(g81Var);
        File file = g81Var.a;
        long lastModified = file.lastModified();
        String M0 = g81Var.h == 5 ? fg6.M0(2131753926, null) : file.getName();
        String s = fg6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        hmaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            hmaVar.setPhoto(file.getPath());
        }
        hmaVar.getImageView().setRoundRadius(ul.M(g81Var.h == 5 ? 20.0f : 4.0f));
        r81Var.d = z2;
        r81Var.c.setText(ul.j0(g81Var.c, false, false));
        r81Var.a.a(this.r.h.j.contains(g81Var), z);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        r81 r81Var = new r81(this, viewGroup.getContext(), (byte) 0);
        r81Var.e = (byte) 2;
        r81Var.b.addView(new hma(3, null, viewGroup.getContext()));
        return new md9(r81Var);
    }
}
