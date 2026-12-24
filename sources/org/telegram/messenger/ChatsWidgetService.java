package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        el2 el2Var = new el2();
        el2Var.a = new ArrayList();
        el2Var.g = new mv6();
        el2Var.h = new mv6();
        el2Var.b = applicationContext;
        l8c.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        el2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            el2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        el2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || el2Var.d == null;
        return el2Var;
    }
}
