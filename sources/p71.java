// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
            arrayList.add(new rp6(0, ((q71) arrayList2.get(i)).d.a.getPath(), 0, ((q71) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        o71 o71Var = (o71) view;
        mha mhaVar = (mha) o71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        d71 d71Var = ((q71) arrayList.get(i)).d;
        boolean z = d71Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(d71Var);
        File file = d71Var.a;
        long lastModified = file.lastModified();
        String M0 = d71Var.h == 5 ? sc6.M0(2131753926, null) : file.getName();
        String s = sc6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        mhaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            mhaVar.setPhoto(file.getPath());
        }
        mhaVar.getImageView().setRoundRadius(gl.M(d71Var.h == 5 ? 20.0f : 4.0f));
        o71Var.d = z2;
        o71Var.c.setText(gl.j0(d71Var.c, false, false));
        o71Var.a.a(this.r.h.j.contains(d71Var), z);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        o71 o71Var = new o71(this, viewGroup.getContext(), (byte) 0);
        o71Var.e = (byte) 2;
        o71Var.b.addView(new mha(3, null, viewGroup.getContext()));
        return new v89(o71Var);
    }
}
