// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p71 extends k71 {
    public final ArrayList n;
    public final /* synthetic */ x71 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p71(x71 x71Var) {
        super(x71Var, 2);
        this.r = x71Var;
        this.n = new ArrayList();
    }

    @Override // k71, j71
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
            arrayList.add(new uq6(0, ((q71) arrayList2.get(i)).d.a.getPath(), 0, ((q71) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        o71 o71Var = (o71) view;
        sia siaVar = (sia) o71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        d71 d71Var = ((q71) arrayList.get(i)).d;
        boolean z = d71Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(d71Var);
        File file = d71Var.a;
        long lastModified = file.lastModified();
        String M0 = d71Var.h == 5 ? xd6.M0(2131753926, null) : file.getName();
        String s = xd6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        siaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            siaVar.setPhoto(file.getPath());
        }
        siaVar.getImageView().setRoundRadius(hl.M(d71Var.h == 5 ? 20.0f : 4.0f));
        o71Var.d = z2;
        o71Var.c.setText(hl.j0(d71Var.c, false, false));
        o71Var.a.a(this.r.h.j.contains(d71Var), z);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        o71 o71Var = new o71(this, viewGroup.getContext(), (byte) 0);
        o71Var.e = (byte) 2;
        o71Var.b.addView(new sia(3, null, viewGroup.getContext()));
        return new ba9(o71Var);
    }
}
