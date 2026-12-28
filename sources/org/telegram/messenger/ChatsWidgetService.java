package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ii2 ii2Var = new ii2();
        ii2Var.a = new ArrayList();
        ii2Var.g = new xo6();
        ii2Var.h = new xo6();
        ii2Var.b = applicationContext;
        aje.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ii2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ii2Var.d = j5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ii2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ii2Var.d == null;
        return ii2Var;
    }
}
