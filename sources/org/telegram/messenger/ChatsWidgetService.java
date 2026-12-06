package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        hi2 hi2Var = new hi2();
        hi2Var.a = new ArrayList();
        hi2Var.g = new qm6();
        hi2Var.h = new qm6();
        hi2Var.b = applicationContext;
        svb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        hi2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            hi2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        hi2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || hi2Var.d == null;
        return hi2Var;
    }
}
