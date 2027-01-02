// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt2 implements q79, vu7, te {
    public final /* synthetic */ ContactsActivity a;

    public /* synthetic */ tt2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        d89 adapter = contactsActivity.d.getAdapter();
        vt2 vt2Var = contactsActivity.b;
        if (adapter == vt2Var) {
            int S = vt2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            w31 w31Var = w31.x;
            if (w31Var != null) {
                w31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof vhf)) {
            contactsActivity.u0((vhf) view);
            return true;
        }
        if (z || contactsActivity.N || !(view instanceof ww8)) {
            return false;
        }
        ww8 ww8Var = (ww8) view;
        if (ww8Var.getUser() != null && ww8Var.getUser().contact) {
            contactsActivity.u0(ww8Var);
        }
        return true;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ContactsActivity contactsActivity = this.a;
        xj6 xj6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(xj6Var.m());
        for (int i2 = 0; i2 < xj6Var.m(); i2++) {
            arrayList.add((w8d) xj6Var.f(xj6Var.j(i2)));
        }
        wu2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                w8d w8dVar = (w8d) arrayList.get(i3);
                ppb ppbVar = (ppb) contactsController.j0.get(Long.valueOf(w8dVar.id));
                w8dVar.contact = false;
                contactsController.i0.remove(ppbVar);
                contactsController.j0.remove(Long.valueOf(w8dVar.id));
                hashMap.put(w8dVar, ppbVar);
            }
            contactsController.d(false);
            jq7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = rd7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(jq7.N, new Object[0]);
            o31 o31Var = new o31(parentActivity, contactsActivity.getResourceProvider());
            o31Var.setTimer();
            o31Var.b.setText(md6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            u31 u31Var = new u31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            u31Var.b = new x92(contactsController, hashMap, (byte) 28);
            u31Var.c = new ku2(contactsController, arrayList, (byte) 2);
            o31Var.setButton(u31Var);
            w31.g(contactsActivity, o31Var, 5000).j();
        }
        contactsActivity.n0();
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        wh0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.j0();
        contactsActivity.i0();
        return mbg.b;
    }
}
