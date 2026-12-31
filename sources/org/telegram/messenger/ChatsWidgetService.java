package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        wg2 wg2Var = new wg2();
        wg2Var.a = new ArrayList();
        wg2Var.g = new bm6();
        wg2Var.h = new bm6();
        wg2Var.b = applicationContext;
        ave.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        wg2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            wg2Var.d = l5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        wg2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || wg2Var.d == null;
        return wg2Var;
    }
}
