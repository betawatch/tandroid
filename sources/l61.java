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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l61 {
    public final Context a;
    public final int b;
    public final ule c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public dub l;
    public int m;
    public boolean n;

    public l61(e eVar, Runnable runnable) {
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
    public final void a(ArrayList arrayList, f8f f8fVar, boolean z) {
        String str;
        f8fVar.V();
        int d = d();
        str = "";
        if (!this.h) {
            String M0 = (d & 1) != 0 ? fj6.M0(2131750699, null) : "";
            if ((d & 2) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(fj6.M0(2131750650, null));
            }
            if ((d & 4) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(fj6.M0(2131750714, null));
            }
            if ((d & 8) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(fj6.M0(2131750641, null));
            }
            ArrayList arrayList2 = this.j;
            if (!arrayList2.isEmpty()) {
                if (TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(fj6.H(',', "Chats", arrayList2.size()));
                } else {
                    StringBuilder l = h50.l(M0, " + ");
                    l.append(arrayList2.size());
                    M0 = l.toString();
                }
            }
            if (TextUtils.isEmpty(M0)) {
                M0 = fj6.M0(2131752720, null);
            }
            v6f f = v6f.f(fj6.M0(2131752721, null), M0, 101);
            f.g = z;
            arrayList.add(f);
        }
        boolean z2 = this.i;
        boolean z3 = this.h;
        if (!z2) {
        }
        str = (d & 1) != 0 ? fj6.M0(2131750699, null) : "";
        if ((d & 2) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(fj6.M0(2131750650, null));
        }
        if ((d & 4) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(fj6.M0(2131750714, null));
        }
        if ((d & 8) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(fj6.M0(2131750641, null));
        }
        ArrayList arrayList3 = this.k;
        if (!arrayList3.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str = str.concat(fj6.H(',', "Chats", arrayList3.size()));
            } else {
                StringBuilder l2 = h50.l(str, " + ");
                l2.append(arrayList3.size());
                str = l2.toString();
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = fj6.M0(2131752722, null);
        }
        v6f f2 = v6f.f(fj6.M0(2131752723, null), str, ex7.n1);
        f2.g = z;
        arrayList.add(f2);
        f8fVar.U();
    }

    public final t4c b() {
        t4c t4cVar = new t4c();
        int d = d();
        t4cVar.flags = d & (-49);
        t4cVar.existing_chats = (d & 1) != 0;
        t4cVar.new_chats = (d & 2) != 0;
        t4cVar.contacts = (d & 4) != 0;
        t4cVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        t4cVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            t4cVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                t4cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            mk7 w12 = mk7.w1(t9f.w0);
            t4cVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                t4cVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return t4cVar;
    }

    public final dub c() {
        dub dubVar = new dub();
        int d = d();
        dubVar.flags = d & (-49);
        dubVar.existing_chats = (d & 1) != 0;
        dubVar.new_chats = (d & 2) != 0;
        dubVar.contacts = (d & 4) != 0;
        dubVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        dubVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            dubVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                dubVar.users.add((Long) arrayList2.get(i));
            }
        }
        if (!this.h) {
            mk7 w12 = mk7.w1(t9f.w0);
            dubVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                dubVar.users.add((Long) arrayList.get(i2));
            }
        }
        return dubVar;
    }

    public final int d() {
        return this.h ? this.g : this.f;
    }

    public final x4c e() {
        x4c x4cVar = new x4c();
        int d = d();
        x4cVar.flags = d & (-49);
        x4cVar.existing_chats = (d & 1) != 0;
        x4cVar.new_chats = (d & 2) != 0;
        x4cVar.contacts = (d & 4) != 0;
        x4cVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        x4cVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            x4cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                x4cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return x4cVar;
    }

    public final iub f() {
        iub iubVar = new iub();
        int d = d();
        iubVar.flags = d & (-49);
        iubVar.existing_chats = (d & 1) != 0;
        iubVar.new_chats = (d & 2) != 0;
        iubVar.contacts = (d & 4) != 0;
        iubVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        iubVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            iubVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                iubVar.users.add((Long) arrayList.get(i));
            }
        }
        return iubVar;
    }

    public final boolean g() {
        dub dubVar = this.l;
        if (dubVar == null || dubVar.exclude_selected != this.h || (dubVar.flags & (-49)) != d()) {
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

    public final boolean h(v6f v6fVar) {
        boolean z;
        int i = v6fVar.d;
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
                if (v6fVar.a != 11) {
                    return false;
                }
                boolean z2 = v6fVar.x;
                String E1 = mk7.w1(this.b).E1(v6fVar.y, false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                String M0 = fj6.M0(!z2 ? 2131752629 : 2131752627, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.a0(null, null, !z2 ? 2131752630 : 2131752628, E1);
                alertDialog$Builder.j(fj6.M0(2131745852, null), new ii(this, z2, v6fVar, b2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
        usersSelectActivity.n = new k61(this, z, b);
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

    public final void i(dub dubVar) {
        this.i = true;
        this.l = dubVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (dubVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = dubVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = dubVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = dubVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(iub iubVar) {
        dub dubVar;
        this.i = false;
        if (iubVar != null) {
            dubVar = new dub();
            this.l = dubVar;
            dubVar.flags = iubVar.flags;
            dubVar.existing_chats = iubVar.existing_chats;
            dubVar.new_chats = iubVar.new_chats;
            dubVar.contacts = iubVar.contacts;
            dubVar.non_contacts = iubVar.non_contacts;
            dubVar.exclude_selected = iubVar.exclude_selected;
            dubVar.users = iubVar.users;
        } else {
            dubVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (dubVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = dubVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = dubVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = dubVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(l8f l8fVar) {
        if (this.h || !this.j.isEmpty() || this.f != 0) {
            return true;
        }
        oy0.H.a();
        View K1 = l8fVar.K1(101);
        int i = -this.m;
        this.m = i;
        nm.F3(i, K1, null);
        l8fVar.E0(l8fVar.J1(101));
        return false;
    }

    public l61(Activity activity, int i, wa2 wa2Var, ule uleVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = wa2Var;
        this.c = uleVar;
    }
}
