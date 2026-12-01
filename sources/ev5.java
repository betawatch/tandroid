// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ev5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ev5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v39 gq7, still in use, count: 8, list:
          (r0v39 gq7) from 0x01f3: IPUT (r2v5 boolean), (r0v39 gq7) (LINE:500) gq7.T boolean
          (r0v39 gq7) from 0x01f5: IGET (r0v39 gq7) A[WRAPPED] (LINE:502) gq7.h0 int[]
          (r0v39 gq7) from 0x01fa: INVOKE (r0v39 gq7), true VIRTUAL call: gq7.e1(boolean):void A[MD:(boolean):void (m)] (LINE:507)
          (r0v39 gq7) from 0x020e: INVOKE (r0v39 gq7) VIRTUAL call: gq7.v0():void A[MD:():void (m)] (LINE:527)
          (r0v39 gq7) from 0x0212: IGET (r3v26 dq7[]) = (r0v39 gq7) (LINE:531) gq7.b dq7[]
          (r0v39 gq7) from 0x0280: IGET (r0v39 gq7) A[WRAPPED] (LINE:641) gq7.V java.util.HashMap
          (r0v39 gq7) from 0x029a: IGET (r0v39 gq7) A[WRAPPED] (LINE:667) gq7.U eq7
          (r0v39 gq7) from 0x0217: IGET (r6v4 zp7[]) = (r0v39 gq7) (LINE:536) gq7.X zp7[]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARN: Removed duplicated region for block: B:293:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0568  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int r17) {
        /*
            Method dump skipped, instructions count: 1466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ev5.b(int):void");
    }
}
