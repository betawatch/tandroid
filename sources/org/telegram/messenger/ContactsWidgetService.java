package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ContactsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        xv2 xv2Var = new xv2();
        xv2Var.a = new ArrayList();
        xv2Var.g = new bm6();
        xv2Var.b = applicationContext;
        ave.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        xv2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            xv2Var.d = l5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        xv2Var.h = sharedPreferences.getBoolean(sb.toString(), false) || xv2Var.d == null;
        return xv2Var;
    }
}
