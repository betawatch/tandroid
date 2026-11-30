// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class co5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ co5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v40 ep7, still in use, count: 8, list:
          (r0v40 ep7) from 0x01eb: IPUT (r2v5 boolean), (r0v40 ep7) (LINE:492) ep7.T boolean
          (r0v40 ep7) from 0x01ed: IGET (r0v40 ep7) A[WRAPPED] (LINE:494) ep7.h0 int[]
          (r0v40 ep7) from 0x01f2: INVOKE (r0v40 ep7), true VIRTUAL call: ep7.c1(boolean):void A[MD:(boolean):void (m)] (LINE:499)
          (r0v40 ep7) from 0x0206: INVOKE (r0v40 ep7) VIRTUAL call: ep7.v0():void A[MD:():void (m)] (LINE:519)
          (r0v40 ep7) from 0x020a: IGET (r3v26 bp7[]) = (r0v40 ep7) (LINE:523) ep7.b bp7[]
          (r0v40 ep7) from 0x0278: IGET (r0v40 ep7) A[WRAPPED] (LINE:633) ep7.V java.util.HashMap
          (r0v40 ep7) from 0x0292: IGET (r0v40 ep7) A[WRAPPED] (LINE:659) ep7.U cp7
          (r0v40 ep7) from 0x020f: IGET (r6v4 yo7[]) = (r0v40 ep7) (LINE:528) ep7.X yo7[]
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
    /* JADX WARN: Removed duplicated region for block: B:289:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0560  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int r17) {
        /*
            Method dump skipped, instructions count: 1466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co5.b(int):void");
    }
}
