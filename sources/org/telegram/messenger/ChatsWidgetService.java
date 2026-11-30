package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        wg2 wg2Var = new wg2();
        wg2Var.a = new ArrayList();
        wg2Var.g = new ej6();
        wg2Var.h = new ej6();
        wg2Var.b = applicationContext;
        pqb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        wg2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            wg2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        wg2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || wg2Var.d == null;
        return wg2Var;
    }
}
