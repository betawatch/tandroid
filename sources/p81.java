// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p81 extends j81 {
    public final ArrayList n;
    public final /* synthetic */ x81 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p81(x81 x81Var) {
        super(x81Var, 2);
        this.r = x81Var;
        this.n = new ArrayList();
    }

    @Override // j81, i81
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
            arrayList.add(new lq6(0, ((q81) arrayList2.get(i)).d.a.getPath(), 0, ((q81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        o81 o81Var = (o81) view;
        tha thaVar = (tha) o81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        c81 c81Var = ((q81) arrayList.get(i)).d;
        boolean z = c81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(c81Var);
        File file = c81Var.a;
        long lastModified = file.lastModified();
        String M0 = c81Var.h == 5 ? nd6.M0(2131753902, null) : file.getName();
        String s = nd6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        thaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            thaVar.setPhoto(file.getPath());
        }
        thaVar.getImageView().setRoundRadius(hm.L(c81Var.h == 5 ? 20.0f : 4.0f));
        o81Var.d = z2;
        o81Var.c.setText(hm.i0(c81Var.c, false, false));
        o81Var.a.a(this.r.h.j.contains(c81Var), z);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        o81 o81Var = new o81(this, viewGroup.getContext(), (byte) 0);
        o81Var.e = (byte) 2;
        o81Var.b.addView(new tha(3, null, viewGroup.getContext()));
        return new e99(o81Var);
    }
}
