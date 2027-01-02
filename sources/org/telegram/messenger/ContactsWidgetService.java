package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ContactsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        zu2 zu2Var = new zu2();
        zu2Var.a = new ArrayList();
        zu2Var.g = new xj6();
        zu2Var.b = applicationContext;
        eve.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        zu2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            zu2Var.d = l5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        zu2Var.h = sharedPreferences.getBoolean(sb.toString(), false) || zu2Var.d == null;
        return zu2Var;
    }
}
