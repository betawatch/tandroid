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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t51 {
    public final Context a;
    public final int b;
    public final ave c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public aib l;
    public int m;
    public boolean n;

    public t51(e eVar, Runnable runnable) {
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
    public final void a(ArrayList arrayList, jgf jgfVar, boolean z) {
        String str;
        jgfVar.V();
        int d = d();
        str = "";
        if (!this.h) {
            String M0 = (d & 1) != 0 ? md6.M0(2131750699, null) : "";
            if ((d & 2) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(md6.M0(2131750650, null));
            }
            if ((d & 4) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(md6.M0(2131750714, null));
            }
            if ((d & 8) != 0) {
                if (!TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(", ");
                }
                M0 = M0.concat(md6.M0(2131750641, null));
            }
            ArrayList arrayList2 = this.j;
            if (!arrayList2.isEmpty()) {
                if (TextUtils.isEmpty(M0)) {
                    M0 = M0.concat(md6.H(',', "Chats", arrayList2.size()));
                } else {
                    StringBuilder l = b50.l(M0, " + ");
                    l.append(arrayList2.size());
                    M0 = l.toString();
                }
            }
            if (TextUtils.isEmpty(M0)) {
                M0 = md6.M0(2131752720, null);
            }
            zef f = zef.f(md6.M0(2131752721, null), M0, 101);
            f.g = z;
            arrayList.add(f);
        }
        boolean z2 = this.i;
        boolean z3 = this.h;
        if (!z2) {
        }
        str = (d & 1) != 0 ? md6.M0(2131750699, null) : "";
        if ((d & 2) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(md6.M0(2131750650, null));
        }
        if ((d & 4) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(md6.M0(2131750714, null));
        }
        if ((d & 8) != 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat(", ");
            }
            str = str.concat(md6.M0(2131750641, null));
        }
        ArrayList arrayList3 = this.k;
        if (!arrayList3.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str = str.concat(md6.H(',', "Chats", arrayList3.size()));
            } else {
                StringBuilder l2 = b50.l(str, " + ");
                l2.append(arrayList3.size());
                str = l2.toString();
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = md6.M0(2131752722, null);
        }
        zef f2 = zef.f(md6.M0(2131752723, null), str, jq7.n1);
        f2.g = z;
        arrayList.add(f2);
        jgfVar.U();
    }

    public final cyb b() {
        cyb cybVar = new cyb();
        int d = d();
        cybVar.flags = d & (-49);
        cybVar.existing_chats = (d & 1) != 0;
        cybVar.new_chats = (d & 2) != 0;
        cybVar.contacts = (d & 4) != 0;
        cybVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        cybVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            rd7 w1 = rd7.w1(yhf.w0);
            cybVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                cybVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            rd7 w12 = rd7.w1(yhf.w0);
            cybVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                cybVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return cybVar;
    }

    public final aib c() {
        aib aibVar = new aib();
        int d = d();
        aibVar.flags = d & (-49);
        aibVar.existing_chats = (d & 1) != 0;
        aibVar.new_chats = (d & 2) != 0;
        aibVar.contacts = (d & 4) != 0;
        aibVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        aibVar.exclude_selected = z;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = z ? arrayList : this.j;
        if (!arrayList2.isEmpty()) {
            rd7 w1 = rd7.w1(yhf.w0);
            aibVar.flags |= 16;
            for (int i = 0; i < arrayList2.size(); i++) {
                Long l = (Long) arrayList2.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                aibVar.users.add((Long) arrayList2.get(i));
            }
        }
        if (!this.h) {
            rd7 w12 = rd7.w1(yhf.w0);
            aibVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Long l2 = (Long) arrayList.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                aibVar.users.add((Long) arrayList.get(i2));
            }
        }
        return aibVar;
    }

    public final int d() {
        return this.h ? this.g : this.f;
    }

    public final gyb e() {
        gyb gybVar = new gyb();
        int d = d();
        gybVar.flags = d & (-49);
        gybVar.existing_chats = (d & 1) != 0;
        gybVar.new_chats = (d & 2) != 0;
        gybVar.contacts = (d & 4) != 0;
        gybVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        gybVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            rd7 w1 = rd7.w1(yhf.w0);
            gybVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                gybVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return gybVar;
    }

    public final gib f() {
        gib gibVar = new gib();
        int d = d();
        gibVar.flags = d & (-49);
        gibVar.existing_chats = (d & 1) != 0;
        gibVar.new_chats = (d & 2) != 0;
        gibVar.contacts = (d & 4) != 0;
        gibVar.non_contacts = (d & 8) != 0;
        boolean z = this.h;
        gibVar.exclude_selected = z;
        ArrayList arrayList = z ? this.k : this.j;
        if (!arrayList.isEmpty()) {
            rd7 w1 = rd7.w1(yhf.w0);
            gibVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                gibVar.users.add((Long) arrayList.get(i));
            }
        }
        return gibVar;
    }

    public final boolean g() {
        aib aibVar = this.l;
        if (aibVar == null || aibVar.exclude_selected != this.h || (aibVar.flags & (-49)) != d()) {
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

    public final boolean h(zef zefVar) {
        boolean z;
        int i = zefVar.d;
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
                if (zefVar.a != 11) {
                    return false;
                }
                boolean z2 = zefVar.x;
                String E1 = rd7.w1(this.b).E1(zefVar.y, false);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                String M0 = md6.M0(!z2 ? 2131752629 : 2131752627, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.a0(null, null, !z2 ? 2131752630 : 2131752628, E1);
                alertDialog$Builder.j(md6.M0(2131745852, null), new mi(this, z2, zefVar, b2));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                if (eVar != null) {
                    eVar.showDialog(bfVar);
                    return true;
                }
                bfVar.show();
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
        usersSelectActivity.n = new s51(this, z, b);
        if (eVar != null) {
            eVar.presentFragment(usersSelectActivity);
            return true;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return true;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        T.showAsSheet(usersSelectActivity, th0Var);
        return true;
    }

    public final void i(aib aibVar) {
        this.i = true;
        this.l = aibVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (aibVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = aibVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = aibVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = aibVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(gib gibVar) {
        aib aibVar;
        this.i = false;
        if (gibVar != null) {
            aibVar = new aib();
            this.l = aibVar;
            aibVar.flags = gibVar.flags;
            aibVar.existing_chats = gibVar.existing_chats;
            aibVar.new_chats = gibVar.new_chats;
            aibVar.contacts = gibVar.contacts;
            aibVar.non_contacts = gibVar.non_contacts;
            aibVar.exclude_selected = gibVar.exclude_selected;
            aibVar.users = gibVar.users;
        } else {
            aibVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (aibVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = aibVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = aibVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = aibVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(ogf ogfVar) {
        if (this.h || !this.j.isEmpty() || this.f != 0) {
            return true;
        }
        yx0.H.a();
        View K1 = ogfVar.K1(101);
        int i = -this.m;
        this.m = i;
        pm.F3(i, K1, null);
        ogfVar.E0(ogfVar.J1(101));
        return false;
    }

    public t51(Activity activity, int i, w82 w82Var, ave aveVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = w82Var;
        this.c = aveVar;
    }
}
