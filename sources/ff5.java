// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ff5 extends z79 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public f65 f;
    public String h;
    public int n;
    public final /* synthetic */ gf5 r;

    public ff5(gf5 gf5Var, Context context) {
        this.r = gf5Var;
        this.c = context;
        C(true);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return d(z89Var.b()) == 0;
    }

    public final void E(String str) {
        gf5 gf5Var = this.r;
        if (gf5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            a89 a89Var = gf5Var.d;
            if (isEmpty) {
                a89Var.setBackground(null);
            } else {
                fwe.h(eve.X5, gf5Var.getResourceProvider(), a89Var);
            }
        }
        if (this.n != 0) {
            gf5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        f65 f65Var = this.f;
        if (f65Var != null) {
            pm.r(f65Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        r0b r0bVar = gf5Var.b;
        if (isEmpty2) {
            r0bVar.setVisibility(8);
            gf5Var.b.e(false, true);
            return;
        }
        int visibility = r0bVar.getVisibility();
        r0b r0bVar2 = gf5Var.b;
        if (visibility != 0) {
            r0bVar2.setVisibility(0);
            gf5Var.b.e(true, false);
        } else {
            r0bVar2.e(true, true);
        }
        f65 f65Var2 = new f65(this, str, (byte) 11);
        this.f = f65Var2;
        pm.i3(f65Var2, 300L);
    }

    @Override // d89
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // d89
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((jpd) arrayList.get(i)).set.id;
    }

    @Override // d89
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        ArrayList arrayList;
        if (d(i) != 0) {
            return;
        }
        boolean z = i > this.d.size();
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        j1b j1bVar = (j1b) z89Var.a;
        jpd jpdVar = (jpd) arrayList.get(i);
        j1bVar.d(jpdVar, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        gf5 gf5Var = this.r;
        ave resourceProvider = gf5Var.getResourceProvider();
        uzc uzcVar = jpdVar.set;
        String str2 = uzcVar.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(uzcVar.title);
            spannableString.setSpan(new to4(eve.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            j1bVar.b.setText(spannableString);
        }
        int indexOf2 = uzcVar.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = uzcVar.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + uzcVar.short_name);
            spannableString2.setSpan(new to4(eve.k6, resourceProvider), length, lowerCase.length() + length, 0);
            j1bVar.c.setText(spannableString2);
        }
        jpd jpdVar2 = gf5Var.r;
        j1bVar.b(jpdVar.set.id == (jpdVar2 != null ? jpdVar2.set.id : gf5Var.j0(gf5Var.w) != null ? gf5Var.j0(gf5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        j1b j1bVar;
        if (i != 0) {
            int i2 = eve.v6;
            gf5 gf5Var = this.r;
            bh5 bh5Var = new bh5(this.c, i2, 21, 0, 0, false, false, gf5Var.getResourceProvider());
            bh5Var.setText(md6.M0(gf5Var.R ? 2131752042 : 2131752041, null));
            j1bVar = bh5Var;
        } else {
            j1b j1bVar2 = new j1b(this.c, 3);
            fwe.h(eve.X5, null, j1bVar2);
            j1bVar = j1bVar2;
        }
        j1bVar.setLayoutParams(new l89(-1, -2));
        return new k79(j1bVar);
    }
}
