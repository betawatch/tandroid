package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ph2 ph2Var = new ph2();
        ph2Var.a = new ArrayList();
        ph2Var.g = new fl6();
        ph2Var.h = new fl6();
        ph2Var.b = applicationContext;
        etb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ph2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ph2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ph2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ph2Var.d == null;
        return ph2Var;
    }
}
