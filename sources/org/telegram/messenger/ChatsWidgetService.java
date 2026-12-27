package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        uk2 uk2Var = new uk2();
        uk2Var.a = new ArrayList();
        uk2Var.g = new dv6();
        uk2Var.h = new dv6();
        uk2Var.b = applicationContext;
        fqd.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        uk2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            uk2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        uk2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || uk2Var.d == null;
        return uk2Var;
    }
}
