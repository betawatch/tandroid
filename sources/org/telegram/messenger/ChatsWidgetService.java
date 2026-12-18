package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ak2 ak2Var = new ak2();
        ak2Var.a = new ArrayList();
        ak2Var.g = new cu6();
        ak2Var.h = new cu6();
        ak2Var.b = applicationContext;
        j6c.P(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ak2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ak2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ak2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ak2Var.d == null;
        return ak2Var;
    }
}
