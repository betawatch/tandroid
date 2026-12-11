package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        li2 li2Var = new li2();
        li2Var.a = new ArrayList();
        li2Var.g = new vn6();
        li2Var.h = new vn6();
        li2Var.b = applicationContext;
        jwb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        li2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            li2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        li2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || li2Var.d == null;
        return li2Var;
    }
}
