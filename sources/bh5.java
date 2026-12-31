// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bh5 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public b85 f;
    public String h;
    public int n;
    public final /* synthetic */ ch5 r;

    public bh5(ch5 ch5Var, Context context) {
        this.r = ch5Var;
        this.c = context;
        C(true);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return d(rc9Var.b()) == 0;
    }

    public final void E(String str) {
        ch5 ch5Var = this.r;
        if (ch5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            rb9 rb9Var = ch5Var.d;
            if (isEmpty) {
                rb9Var.setBackground(null);
            } else {
                bwe.h(ave.X5, ch5Var.getResourceProvider(), rb9Var);
            }
        }
        if (this.n != 0) {
            ch5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        b85 b85Var = this.f;
        if (b85Var != null) {
            pm.r(b85Var);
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
        r5b r5bVar = ch5Var.b;
        if (isEmpty2) {
            r5bVar.setVisibility(8);
            ch5Var.b.e(false, true);
            return;
        }
        int visibility = r5bVar.getVisibility();
        r5b r5bVar2 = ch5Var.b;
        if (visibility != 0) {
            r5bVar2.setVisibility(0);
            ch5Var.b.e(true, false);
        } else {
            r5bVar2.e(true, true);
        }
        b85 b85Var2 = new b85(this, str, (byte) 11);
        this.f = b85Var2;
        pm.i3(b85Var2, 300L);
    }

    @Override // vb9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // vb9
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((dpd) arrayList.get(i)).set.id;
    }

    @Override // vb9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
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
        j6b j6bVar = (j6b) rc9Var.a;
        dpd dpdVar = (dpd) arrayList.get(i);
        j6bVar.d(dpdVar, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ch5 ch5Var = this.r;
        wue resourceProvider = ch5Var.getResourceProvider();
        rzc rzcVar = dpdVar.set;
        String str2 = rzcVar.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(rzcVar.title);
            spannableString.setSpan(new nq4(ave.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            j6bVar.b.setText(spannableString);
        }
        int indexOf2 = rzcVar.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = rzcVar.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + rzcVar.short_name);
            spannableString2.setSpan(new nq4(ave.k6, resourceProvider), length, lowerCase.length() + length, 0);
            j6bVar.c.setText(spannableString2);
        }
        dpd dpdVar2 = ch5Var.r;
        j6bVar.b(dpdVar.set.id == (dpdVar2 != null ? dpdVar2.set.id : ch5Var.k0(ch5Var.w) != null ? ch5Var.k0(ch5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        j6b j6bVar;
        if (i != 0) {
            int i2 = ave.v6;
            ch5 ch5Var = this.r;
            xi5 xi5Var = new xi5(this.c, i2, 21, 0, 0, false, false, ch5Var.getResourceProvider());
            xi5Var.setText(rf6.M0(ch5Var.R ? 2131752042 : 2131752041, null));
            j6bVar = xi5Var;
        } else {
            j6b j6bVar2 = new j6b(this.c, 3);
            bwe.h(ave.X5, null, j6bVar2);
            j6bVar = j6bVar2;
        }
        j6bVar.setLayoutParams(new dc9(-1, -2));
        return new bb9(j6bVar);
    }
}
