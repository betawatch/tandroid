// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k61 {
    public final Context a;
    public final int b;
    public final wie c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public vrb l;
    public int m;
    public boolean n;

    public k61(e eVar, Runnable runnable) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = eVar.getContext();
        this.b = eVar.getCurrentAccount();
        this.d = eVar;
        this.e = runnable;
        this.c = eVar.getResourceProvider();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r5 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c6, code lost:
    
        if (r5 != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ArrayList arrayList, o4f o4fVar, boolean z) {
        String str;
        o4fVar.V();
        int d = d();
        str = "";
        if (!this.h) {
            String M0 = (d & 1) != 0 ? ki6.M0(2131750699, null) : "";
            if ((d & 2) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(ki6.M0(2131750650, null));
            }
            if ((d & 4) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(ki6.M0(2131750714, null));
            }
            if ((d & 8) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(ki6.M0(2131750641, null));
            }
            ArrayList arrayList2 = this.j;
            if (!arrayList2.isEmpty()) {
                if (TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(ki6.H(',', "Chats", arrayList2.size()));
                } else {
                    StringBuilder l = h50.l(M0, " + ");
                    l.append(arrayList2.size());
                    M0 = l.toString();
                }
            }
            if (TextUtils.isEmpty(M0)) {
                M0 = ki6.M0(2131752720, null);
            }
            d3f f = d3f.f(ki6.M0(2131752721, null), M0, 101);
            f.g = z;
            arrayList.add(f);
        }
        boolean z2 = this.i;
        boolean z3 = this.h;
        if (!z2) {
        }
        str = (d & 1) != 0 ? ki6.M0(2131750699, null) : "";
        if ((d & 2) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(ki6.M0(2131750650, null));
        }
        if ((d & 4) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(ki6.M0(2131750714, null));
        }
        if ((d & 8) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(ki6.M0(2131750641, null));
        }
        ArrayList arrayList3 = this.k;
        if (!arrayList3.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str = str.concat(ki6.H(',', "Chats", arrayList3.size()));
            } else {
                StringBuilder l2 = h50.l(str, " + ");
                l2.append(arrayList3.size());
                str = l2.toString();
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = ki6.M0(2131752722, null);
        }
        d3f f2 = d3f.f(ki6.M0(2131752723, null), str, yv7.n1);
        f2.g = z;
        arrayList.add(f2);
        o4fVar.U();
    }

    public final c2c b() {
        c2c c2cVar = new c2c();
        int d = d();
        c2cVar.flags = d & (-49);
        c2cVar.existing_chats = (d & 1) != 0;
        c2cVar.new_chats = (d & 2) != 0;
        c2cVar.contacts = (d & 4) != 0;
        c2cVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        c2cVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            c2cVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                c2cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            gj7 w12 = gj7.w1(b6f.w0);
            c2cVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                c2cVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return c2cVar;
    }

    public final vrb c() {
        vrb vrbVar = new vrb();
        int d = d();
        vrbVar.flags = d & (-49);
        vrbVar.existing_chats = (d & 1) != 0;
        vrbVar.new_chats = (d & 2) != 0;
        vrbVar.contacts = (d & 4) != 0;
        vrbVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        vrbVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            vrbVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                vrbVar.users.add((Long) arrayList2.get(i));
            }
        }
        if (!this.h) {
            gj7 w12 = gj7.w1(b6f.w0);
            vrbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                vrbVar.users.add((Long) arrayList.get(i2));
            }
        }
        return vrbVar;
    }

    public final int d() {
        return this.h ? this.g : this.f;
    }

    public final g2c e() {
        g2c g2cVar = new g2c();
        int d = d();
        g2cVar.flags = d & (-49);
        g2cVar.existing_chats = (d & 1) != 0;
        g2cVar.new_chats = (d & 2) != 0;
        g2cVar.contacts = (d & 4) != 0;
        g2cVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        g2cVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            g2cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                g2cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return g2cVar;
    }

    public final asb f() {
        asb asbVar = new asb();
        int d = d();
        asbVar.flags = d & (-49);
        asbVar.existing_chats = (d & 1) != 0;
        asbVar.new_chats = (d & 2) != 0;
        asbVar.contacts = (d & 4) != 0;
        asbVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        asbVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            asbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                asbVar.users.add((Long) arrayList.get(i));
            }
        }
        return asbVar;
    }

    public final boolean g() {
        vrb vrbVar = this.l;
        if (vrbVar == null || vrbVar.exclude_selected != this.h || (vrbVar.flags & (-49)) != d()) {
            return true;
        }
        boolean z = this.h;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (arrayList2.size() != this.l.users.size()) {
            return true;
        }
        for (int i = 0; i < arrayList2.size(); i++) {
            if (!this.l.users.contains(arrayList2.get(i))) {
                return true;
            }
        }
        if (this.i && !this.h) {
            if (arrayList.size() != this.l.exclude_users.size()) {
                return true;
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!this.l.exclude_users.contains(arrayList.get(i2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean h(d3f d3fVar) {
        boolean z;
        int i = d3fVar.d;
        e eVar = this.d;
        byte b = 0;
        byte b2 = 1;
        if (i == 101) {
            z = true;
        } else {
            if (i != 103) {
                Runnable runnable = this.e;
                if (i == 102) {
                    runnable.run();
                    return true;
                }
                if (i == 104) {
                    runnable.run();
                    return true;
                }
                if (d3fVar.a != 11) {
                    return false;
                }
                boolean z2 = d3fVar.x;
                String E1 = gj7.w1(this.b).E1(d3fVar.y, false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                String M0 = ki6.M0(!z2 ? 2131752629 : 2131752627, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.a0(null, null, !z2 ? 2131752630 : 2131752628, E1);
                alertDialog$Builder.j(ki6.M0(2131745885, null), new ii(this, z2, d3fVar, b2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                if (eVar != null) {
                    eVar.showDialog(zeVar);
                    return true;
                }
                zeVar.show();
                return true;
            }
            z = false;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(d(), z ? this.j : this.k, z);
        usersSelectActivity.y = (byte) 2;
        usersSelectActivity.K = false;
        boolean z3 = this.i;
        usersSelectActivity.J = (!z3 || this.h || z) ? false : true;
        usersSelectActivity.K = false;
        usersSelectActivity.L = z3;
        usersSelectActivity.M = !z && this.n;
        usersSelectActivity.n = new j61(this, z, b);
        if (eVar != null) {
            eVar.presentFragment(usersSelectActivity);
            return true;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return true;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        T.showAsSheet(usersSelectActivity, ai0Var);
        return true;
    }

    public final void i(vrb vrbVar) {
        this.i = true;
        this.l = vrbVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (vrbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = vrbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = vrbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = vrbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(asb asbVar) {
        vrb vrbVar;
        this.i = false;
        if (asbVar != null) {
            vrbVar = new vrb();
            this.l = vrbVar;
            vrbVar.flags = asbVar.flags;
            vrbVar.existing_chats = asbVar.existing_chats;
            vrbVar.new_chats = asbVar.new_chats;
            vrbVar.contacts = asbVar.contacts;
            vrbVar.non_contacts = asbVar.non_contacts;
            vrbVar.exclude_selected = asbVar.exclude_selected;
            vrbVar.users = asbVar.users;
        } else {
            vrbVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (vrbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = vrbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = vrbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = vrbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(t4f t4fVar) {
        if (this.h || !this.j.isEmpty() || this.f != 0) {
            return true;
        }
        oy0.H.a();
        View K1 = t4fVar.K1(101);
        int i = -this.m;
        this.m = i;
        nm.F3(i, K1, null);
        t4fVar.E0(t4fVar.J1(101));
        return false;
    }

    public k61(Activity activity, int i, va2 va2Var, wie wieVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = va2Var;
        this.c = wieVar;
    }
}
