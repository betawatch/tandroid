// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
            arrayList.add(new sr6(0, ((b81) arrayList2.get(i)).d.a.getPath(), 0, ((b81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        z71 z71Var = (z71) view;
        xja xjaVar = (xja) z71Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        o71 o71Var = ((b81) arrayList.get(i)).d;
        boolean z = o71Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(o71Var);
        File file = o71Var.a;
        long lastModified = file.lastModified();
        String M0 = o71Var.h == 5 ? ve6.M0(2131753926, null) : file.getName();
        String s = ve6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        xjaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            xjaVar.setPhoto(file.getPath());
        }
        xjaVar.getImageView().setRoundRadius(gl.M(o71Var.h == 5 ? 20.0f : 4.0f));
        z71Var.d = z2;
        z71Var.c.setText(gl.j0(o71Var.c, false, false));
        z71Var.a.a(this.r.h.j.contains(o71Var), z);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        z71 z71Var = new z71(this, viewGroup.getContext(), (byte) 0);
        z71Var.e = (byte) 2;
        z71Var.b.addView(new xja(3, null, viewGroup.getContext()));
        return new db9(z71Var);
    }
}
