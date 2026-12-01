// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a81 extends v71 {
    public final ArrayList n;
    public final /* synthetic */ i81 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a81(i81 i81Var) {
        super(i81Var, 2);
        this.r = i81Var;
        this.n = new ArrayList();
    }

    @Override // v71, u71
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
            arrayList.add(new rr6(0, ((b81) arrayList2.get(i)).d.a.getPath(), 0, ((b81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        z71 z71Var = (z71) view;
        yja yjaVar = (yja) z71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        o71 o71Var = ((b81) arrayList.get(i)).d;
        boolean z = o71Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(o71Var);
        File file = o71Var.a;
        long lastModified = file.lastModified();
        String M0 = o71Var.h == 5 ? ue6.M0(2131753926, null) : file.getName();
        String s = ue6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        yjaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            yjaVar.setPhoto(file.getPath());
        }
        yjaVar.getImageView().setRoundRadius(gl.M(o71Var.h == 5 ? 20.0f : 4.0f));
        z71Var.d = z2;
        z71Var.c.setText(gl.j0(o71Var.c, false, false));
        z71Var.a.a(this.r.h.j.contains(o71Var), z);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        z71 z71Var = new z71(this, viewGroup.getContext(), (byte) 0);
        z71Var.e = (byte) 2;
        z71Var.b.addView(new yja(3, null, viewGroup.getContext()));
        return new eb9(z71Var);
    }
}
